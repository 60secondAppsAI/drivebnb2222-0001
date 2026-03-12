package com.drivebnb2222.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.drivebnb2222.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.drivebnb2222.domain.TravelCredit;
import com.drivebnb2222.dto.TravelCreditDTO;
import com.drivebnb2222.dto.TravelCreditSearchDTO;
import com.drivebnb2222.dto.TravelCreditPageDTO;
import com.drivebnb2222.service.TravelCreditService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/travelCredit")
@RestController
public class TravelCreditController {

	private final static Logger logger = LoggerFactory.getLogger(TravelCreditController.class);

	@Autowired
	TravelCreditService travelCreditService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<TravelCredit> getAll() {

		List<TravelCredit> travelCredits = travelCreditService.findAll();
		
		return travelCredits;	
	}

	@GetMapping(value = "/{travelCreditId}")
	@ResponseBody
	public TravelCreditDTO getTravelCredit(@PathVariable Integer travelCreditId) {
		
		return (travelCreditService.getTravelCreditDTOById(travelCreditId));
	}

 	@RequestMapping(value = "/addTravelCredit", method = RequestMethod.POST)
	public ResponseEntity<?> addTravelCredit(@RequestBody TravelCreditDTO travelCreditDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = travelCreditService.addTravelCredit(travelCreditDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/travelCredits")
	public ResponseEntity<TravelCreditPageDTO> getTravelCredits(TravelCreditSearchDTO travelCreditSearchDTO) {
 
		return travelCreditService.getTravelCredits(travelCreditSearchDTO);
	}	

	@RequestMapping(value = "/updateTravelCredit", method = RequestMethod.POST)
	public ResponseEntity<?> updateTravelCredit(@RequestBody TravelCreditDTO travelCreditDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = travelCreditService.updateTravelCredit(travelCreditDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
