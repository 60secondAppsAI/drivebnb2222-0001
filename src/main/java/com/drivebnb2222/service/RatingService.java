package com.drivebnb2222.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.drivebnb2222.domain.Rating;
import com.drivebnb2222.dto.RatingDTO;
import com.drivebnb2222.dto.RatingSearchDTO;
import com.drivebnb2222.dto.RatingPageDTO;
import com.drivebnb2222.dto.RatingConvertCriteriaDTO;
import com.drivebnb2222.service.GenericService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface RatingService extends GenericService<Rating, Integer> {

	List<Rating> findAll();

	ResultDTO addRating(RatingDTO ratingDTO, RequestDTO requestDTO);

	ResultDTO updateRating(RatingDTO ratingDTO, RequestDTO requestDTO);

    Page<Rating> getAllRatings(Pageable pageable);

    Page<Rating> getAllRatings(Specification<Rating> spec, Pageable pageable);

	ResponseEntity<RatingPageDTO> getRatings(RatingSearchDTO ratingSearchDTO);
	
	List<RatingDTO> convertRatingsToRatingDTOs(List<Rating> ratings, RatingConvertCriteriaDTO convertCriteria);

	RatingDTO getRatingDTOById(Integer ratingId);



	
}
