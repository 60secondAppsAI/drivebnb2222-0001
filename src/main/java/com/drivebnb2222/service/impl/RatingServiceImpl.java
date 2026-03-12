package com.drivebnb2222.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.drivebnb2222.dao.GenericDAO;
import com.drivebnb2222.service.GenericService;
import com.drivebnb2222.service.impl.GenericServiceImpl;
import com.drivebnb2222.dao.RatingDAO;
import com.drivebnb2222.domain.Rating;
import com.drivebnb2222.dto.RatingDTO;
import com.drivebnb2222.dto.RatingSearchDTO;
import com.drivebnb2222.dto.RatingPageDTO;
import com.drivebnb2222.dto.RatingConvertCriteriaDTO;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import com.drivebnb2222.service.RatingService;
import com.drivebnb2222.util.ControllerUtils;


@Service
public class RatingServiceImpl extends GenericServiceImpl<Rating, Integer> implements RatingService {

    private final static Logger logger = LoggerFactory.getLogger(RatingServiceImpl.class);

	@Autowired
	RatingDAO ratingDao;

	

	@Override
	public GenericDAO<Rating, Integer> getDAO() {
		return (GenericDAO<Rating, Integer>) ratingDao;
	}
	
	public List<Rating> findAll () {
		List<Rating> ratings = ratingDao.findAll();
		
		return ratings;	
		
	}

	public ResultDTO addRating(RatingDTO ratingDTO, RequestDTO requestDTO) {

		Rating rating = new Rating();

		rating.setRatingId(ratingDTO.getRatingId());

		rating.setScore(ratingDTO.getScore());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		rating = ratingDao.save(rating);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Rating> getAllRatings(Pageable pageable) {
		return ratingDao.findAll(pageable);
	}

	public Page<Rating> getAllRatings(Specification<Rating> spec, Pageable pageable) {
		return ratingDao.findAll(spec, pageable);
	}

	public ResponseEntity<RatingPageDTO> getRatings(RatingSearchDTO ratingSearchDTO) {
	
			Integer ratingId = ratingSearchDTO.getRatingId(); 
  			String sortBy = ratingSearchDTO.getSortBy();
			String sortOrder = ratingSearchDTO.getSortOrder();
			String searchQuery = ratingSearchDTO.getSearchQuery();
			Integer page = ratingSearchDTO.getPage();
			Integer size = ratingSearchDTO.getSize();

	        Specification<Rating> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, ratingId, "ratingId"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Rating> ratings = this.getAllRatings(spec, pageable);
		
		//System.out.println(String.valueOf(ratings.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(ratings.getTotalPages()));
		
		List<Rating> ratingsList = ratings.getContent();
		
		RatingConvertCriteriaDTO convertCriteria = new RatingConvertCriteriaDTO();
		List<RatingDTO> ratingDTOs = this.convertRatingsToRatingDTOs(ratingsList,convertCriteria);
		
		RatingPageDTO ratingPageDTO = new RatingPageDTO();
		ratingPageDTO.setRatings(ratingDTOs);
		ratingPageDTO.setTotalElements(ratings.getTotalElements());
		return ResponseEntity.ok(ratingPageDTO);
	}

	public List<RatingDTO> convertRatingsToRatingDTOs(List<Rating> ratings, RatingConvertCriteriaDTO convertCriteria) {
		
		List<RatingDTO> ratingDTOs = new ArrayList<RatingDTO>();
		
		for (Rating rating : ratings) {
			ratingDTOs.add(convertRatingToRatingDTO(rating,convertCriteria));
		}
		
		return ratingDTOs;

	}
	
	public RatingDTO convertRatingToRatingDTO(Rating rating, RatingConvertCriteriaDTO convertCriteria) {
		
		RatingDTO ratingDTO = new RatingDTO();

		ratingDTO.setRatingId(rating.getRatingId());

		ratingDTO.setScore(rating.getScore());
		
		return ratingDTO;
	}

	public ResultDTO updateRating(RatingDTO ratingDTO, RequestDTO requestDTO) {
		
		Rating rating = ratingDao.getById(ratingDTO.getRatingId());
		
		rating.setRatingId(ControllerUtils.setValue(rating.getRatingId(), ratingDTO.getRatingId()));
		
		rating.setScore(ControllerUtils.setValue(rating.getScore(), ratingDTO.getScore()));

        rating = ratingDao.save(rating);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public RatingDTO getRatingDTOById(Integer ratingId) {
	
		Rating rating = ratingDao.getById(ratingId);
		
		RatingConvertCriteriaDTO convertCriteria = new RatingConvertCriteriaDTO();
		return(this.convertRatingToRatingDTO(rating,convertCriteria));
	}

}
