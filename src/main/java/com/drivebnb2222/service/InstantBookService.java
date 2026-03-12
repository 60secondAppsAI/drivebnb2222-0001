package com.drivebnb2222.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.drivebnb2222.domain.InstantBook;
import com.drivebnb2222.dto.InstantBookDTO;
import com.drivebnb2222.dto.InstantBookSearchDTO;
import com.drivebnb2222.dto.InstantBookPageDTO;
import com.drivebnb2222.dto.InstantBookConvertCriteriaDTO;
import com.drivebnb2222.service.GenericService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InstantBookService extends GenericService<InstantBook, Integer> {

	List<InstantBook> findAll();

	ResultDTO addInstantBook(InstantBookDTO instantBookDTO, RequestDTO requestDTO);

	ResultDTO updateInstantBook(InstantBookDTO instantBookDTO, RequestDTO requestDTO);

    Page<InstantBook> getAllInstantBooks(Pageable pageable);

    Page<InstantBook> getAllInstantBooks(Specification<InstantBook> spec, Pageable pageable);

	ResponseEntity<InstantBookPageDTO> getInstantBooks(InstantBookSearchDTO instantBookSearchDTO);
	
	List<InstantBookDTO> convertInstantBooksToInstantBookDTOs(List<InstantBook> instantBooks, InstantBookConvertCriteriaDTO convertCriteria);

	InstantBookDTO getInstantBookDTOById(Integer instantBookId);



	
}
