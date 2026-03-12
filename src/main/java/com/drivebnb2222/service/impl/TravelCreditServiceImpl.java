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
import com.drivebnb2222.dao.TravelCreditDAO;
import com.drivebnb2222.domain.TravelCredit;
import com.drivebnb2222.dto.TravelCreditDTO;
import com.drivebnb2222.dto.TravelCreditSearchDTO;
import com.drivebnb2222.dto.TravelCreditPageDTO;
import com.drivebnb2222.dto.TravelCreditConvertCriteriaDTO;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import com.drivebnb2222.service.TravelCreditService;
import com.drivebnb2222.util.ControllerUtils;


@Service
public class TravelCreditServiceImpl extends GenericServiceImpl<TravelCredit, Integer> implements TravelCreditService {

    private final static Logger logger = LoggerFactory.getLogger(TravelCreditServiceImpl.class);

	@Autowired
	TravelCreditDAO travelCreditDao;

	

	@Override
	public GenericDAO<TravelCredit, Integer> getDAO() {
		return (GenericDAO<TravelCredit, Integer>) travelCreditDao;
	}
	
	public List<TravelCredit> findAll () {
		List<TravelCredit> travelCredits = travelCreditDao.findAll();
		
		return travelCredits;	
		
	}

	public ResultDTO addTravelCredit(TravelCreditDTO travelCreditDTO, RequestDTO requestDTO) {

		TravelCredit travelCredit = new TravelCredit();

		travelCredit.setTravelCreditId(travelCreditDTO.getTravelCreditId());

		travelCredit.setAmount(travelCreditDTO.getAmount());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		travelCredit = travelCreditDao.save(travelCredit);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<TravelCredit> getAllTravelCredits(Pageable pageable) {
		return travelCreditDao.findAll(pageable);
	}

	public Page<TravelCredit> getAllTravelCredits(Specification<TravelCredit> spec, Pageable pageable) {
		return travelCreditDao.findAll(spec, pageable);
	}

	public ResponseEntity<TravelCreditPageDTO> getTravelCredits(TravelCreditSearchDTO travelCreditSearchDTO) {
	
			Integer travelCreditId = travelCreditSearchDTO.getTravelCreditId(); 
  			String sortBy = travelCreditSearchDTO.getSortBy();
			String sortOrder = travelCreditSearchDTO.getSortOrder();
			String searchQuery = travelCreditSearchDTO.getSearchQuery();
			Integer page = travelCreditSearchDTO.getPage();
			Integer size = travelCreditSearchDTO.getSize();

	        Specification<TravelCredit> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, travelCreditId, "travelCreditId"); 
			
			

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

		Page<TravelCredit> travelCredits = this.getAllTravelCredits(spec, pageable);
		
		//System.out.println(String.valueOf(travelCredits.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(travelCredits.getTotalPages()));
		
		List<TravelCredit> travelCreditsList = travelCredits.getContent();
		
		TravelCreditConvertCriteriaDTO convertCriteria = new TravelCreditConvertCriteriaDTO();
		List<TravelCreditDTO> travelCreditDTOs = this.convertTravelCreditsToTravelCreditDTOs(travelCreditsList,convertCriteria);
		
		TravelCreditPageDTO travelCreditPageDTO = new TravelCreditPageDTO();
		travelCreditPageDTO.setTravelCredits(travelCreditDTOs);
		travelCreditPageDTO.setTotalElements(travelCredits.getTotalElements());
		return ResponseEntity.ok(travelCreditPageDTO);
	}

	public List<TravelCreditDTO> convertTravelCreditsToTravelCreditDTOs(List<TravelCredit> travelCredits, TravelCreditConvertCriteriaDTO convertCriteria) {
		
		List<TravelCreditDTO> travelCreditDTOs = new ArrayList<TravelCreditDTO>();
		
		for (TravelCredit travelCredit : travelCredits) {
			travelCreditDTOs.add(convertTravelCreditToTravelCreditDTO(travelCredit,convertCriteria));
		}
		
		return travelCreditDTOs;

	}
	
	public TravelCreditDTO convertTravelCreditToTravelCreditDTO(TravelCredit travelCredit, TravelCreditConvertCriteriaDTO convertCriteria) {
		
		TravelCreditDTO travelCreditDTO = new TravelCreditDTO();

		travelCreditDTO.setTravelCreditId(travelCredit.getTravelCreditId());

		travelCreditDTO.setAmount(travelCredit.getAmount());
		
		return travelCreditDTO;
	}

	public ResultDTO updateTravelCredit(TravelCreditDTO travelCreditDTO, RequestDTO requestDTO) {
		
		TravelCredit travelCredit = travelCreditDao.getById(travelCreditDTO.getTravelCreditId());
		
		travelCredit.setTravelCreditId(ControllerUtils.setValue(travelCredit.getTravelCreditId(), travelCreditDTO.getTravelCreditId()));
		
		travelCredit.setAmount(ControllerUtils.setValue(travelCredit.getAmount(), travelCreditDTO.getAmount()));

        travelCredit = travelCreditDao.save(travelCredit);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TravelCreditDTO getTravelCreditDTOById(Integer travelCreditId) {
	
		TravelCredit travelCredit = travelCreditDao.getById(travelCreditId);
		
		TravelCreditConvertCriteriaDTO convertCriteria = new TravelCreditConvertCriteriaDTO();
		return(this.convertTravelCreditToTravelCreditDTO(travelCredit,convertCriteria));
	}

}
