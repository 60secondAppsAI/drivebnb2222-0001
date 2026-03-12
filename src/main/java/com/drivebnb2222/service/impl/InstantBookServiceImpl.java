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
import com.drivebnb2222.dao.InstantBookDAO;
import com.drivebnb2222.domain.InstantBook;
import com.drivebnb2222.dto.InstantBookDTO;
import com.drivebnb2222.dto.InstantBookSearchDTO;
import com.drivebnb2222.dto.InstantBookPageDTO;
import com.drivebnb2222.dto.InstantBookConvertCriteriaDTO;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import com.drivebnb2222.service.InstantBookService;
import com.drivebnb2222.util.ControllerUtils;


@Service
public class InstantBookServiceImpl extends GenericServiceImpl<InstantBook, Integer> implements InstantBookService {

    private final static Logger logger = LoggerFactory.getLogger(InstantBookServiceImpl.class);

	@Autowired
	InstantBookDAO instantBookDao;

	

	@Override
	public GenericDAO<InstantBook, Integer> getDAO() {
		return (GenericDAO<InstantBook, Integer>) instantBookDao;
	}
	
	public List<InstantBook> findAll () {
		List<InstantBook> instantBooks = instantBookDao.findAll();
		
		return instantBooks;	
		
	}

	public ResultDTO addInstantBook(InstantBookDTO instantBookDTO, RequestDTO requestDTO) {

		InstantBook instantBook = new InstantBook();

		instantBook.setInstantBookId(instantBookDTO.getInstantBookId());

		instantBook.setIsEnabled(instantBookDTO.getIsEnabled());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		instantBook = instantBookDao.save(instantBook);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<InstantBook> getAllInstantBooks(Pageable pageable) {
		return instantBookDao.findAll(pageable);
	}

	public Page<InstantBook> getAllInstantBooks(Specification<InstantBook> spec, Pageable pageable) {
		return instantBookDao.findAll(spec, pageable);
	}

	public ResponseEntity<InstantBookPageDTO> getInstantBooks(InstantBookSearchDTO instantBookSearchDTO) {
	
			Integer instantBookId = instantBookSearchDTO.getInstantBookId(); 
 			String isEnabled = instantBookSearchDTO.getIsEnabled(); 
 			String sortBy = instantBookSearchDTO.getSortBy();
			String sortOrder = instantBookSearchDTO.getSortOrder();
			String searchQuery = instantBookSearchDTO.getSearchQuery();
			Integer page = instantBookSearchDTO.getPage();
			Integer size = instantBookSearchDTO.getSize();

	        Specification<InstantBook> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, instantBookId, "instantBookId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, isEnabled, "isEnabled"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("isEnabled")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<InstantBook> instantBooks = this.getAllInstantBooks(spec, pageable);
		
		//System.out.println(String.valueOf(instantBooks.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(instantBooks.getTotalPages()));
		
		List<InstantBook> instantBooksList = instantBooks.getContent();
		
		InstantBookConvertCriteriaDTO convertCriteria = new InstantBookConvertCriteriaDTO();
		List<InstantBookDTO> instantBookDTOs = this.convertInstantBooksToInstantBookDTOs(instantBooksList,convertCriteria);
		
		InstantBookPageDTO instantBookPageDTO = new InstantBookPageDTO();
		instantBookPageDTO.setInstantBooks(instantBookDTOs);
		instantBookPageDTO.setTotalElements(instantBooks.getTotalElements());
		return ResponseEntity.ok(instantBookPageDTO);
	}

	public List<InstantBookDTO> convertInstantBooksToInstantBookDTOs(List<InstantBook> instantBooks, InstantBookConvertCriteriaDTO convertCriteria) {
		
		List<InstantBookDTO> instantBookDTOs = new ArrayList<InstantBookDTO>();
		
		for (InstantBook instantBook : instantBooks) {
			instantBookDTOs.add(convertInstantBookToInstantBookDTO(instantBook,convertCriteria));
		}
		
		return instantBookDTOs;

	}
	
	public InstantBookDTO convertInstantBookToInstantBookDTO(InstantBook instantBook, InstantBookConvertCriteriaDTO convertCriteria) {
		
		InstantBookDTO instantBookDTO = new InstantBookDTO();

		instantBookDTO.setInstantBookId(instantBook.getInstantBookId());

		instantBookDTO.setIsEnabled(instantBook.getIsEnabled());
		
		return instantBookDTO;
	}

	public ResultDTO updateInstantBook(InstantBookDTO instantBookDTO, RequestDTO requestDTO) {
		
		InstantBook instantBook = instantBookDao.getById(instantBookDTO.getInstantBookId());
		
		instantBook.setInstantBookId(ControllerUtils.setValue(instantBook.getInstantBookId(), instantBookDTO.getInstantBookId()));
		
		instantBook.setIsEnabled(ControllerUtils.setValue(instantBook.getIsEnabled(), instantBookDTO.getIsEnabled()));

        instantBook = instantBookDao.save(instantBook);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public InstantBookDTO getInstantBookDTOById(Integer instantBookId) {
	
		InstantBook instantBook = instantBookDao.getById(instantBookId);
		
		InstantBookConvertCriteriaDTO convertCriteria = new InstantBookConvertCriteriaDTO();
		return(this.convertInstantBookToInstantBookDTO(instantBook,convertCriteria));
	}

}
