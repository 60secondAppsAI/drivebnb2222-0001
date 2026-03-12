package com.drivebnb2222.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.drivebnb2222.domain.TravelCredit;
import com.drivebnb2222.dto.TravelCreditDTO;
import com.drivebnb2222.dto.TravelCreditSearchDTO;
import com.drivebnb2222.dto.TravelCreditPageDTO;
import com.drivebnb2222.dto.TravelCreditConvertCriteriaDTO;
import com.drivebnb2222.service.GenericService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TravelCreditService extends GenericService<TravelCredit, Integer> {

	List<TravelCredit> findAll();

	ResultDTO addTravelCredit(TravelCreditDTO travelCreditDTO, RequestDTO requestDTO);

	ResultDTO updateTravelCredit(TravelCreditDTO travelCreditDTO, RequestDTO requestDTO);

    Page<TravelCredit> getAllTravelCredits(Pageable pageable);

    Page<TravelCredit> getAllTravelCredits(Specification<TravelCredit> spec, Pageable pageable);

	ResponseEntity<TravelCreditPageDTO> getTravelCredits(TravelCreditSearchDTO travelCreditSearchDTO);
	
	List<TravelCreditDTO> convertTravelCreditsToTravelCreditDTOs(List<TravelCredit> travelCredits, TravelCreditConvertCriteriaDTO convertCriteria);

	TravelCreditDTO getTravelCreditDTOById(Integer travelCreditId);



	
}
