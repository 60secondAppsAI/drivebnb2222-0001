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

import com.drivebnb2222.domain.PropertyRule;
import com.drivebnb2222.dto.PropertyRuleDTO;
import com.drivebnb2222.dto.PropertyRuleSearchDTO;
import com.drivebnb2222.dto.PropertyRulePageDTO;
import com.drivebnb2222.service.PropertyRuleService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyRule")
@RestController
public class PropertyRuleController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyRuleController.class);

	@Autowired
	PropertyRuleService propertyRuleService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyRule> getAll() {

		List<PropertyRule> propertyRules = propertyRuleService.findAll();
		
		return propertyRules;	
	}

	@GetMapping(value = "/{propertyRuleId}")
	@ResponseBody
	public PropertyRuleDTO getPropertyRule(@PathVariable Integer propertyRuleId) {
		
		return (propertyRuleService.getPropertyRuleDTOById(propertyRuleId));
	}

 	@RequestMapping(value = "/addPropertyRule", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyRule(@RequestBody PropertyRuleDTO propertyRuleDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyRuleService.addPropertyRule(propertyRuleDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyRules")
	public ResponseEntity<PropertyRulePageDTO> getPropertyRules(PropertyRuleSearchDTO propertyRuleSearchDTO) {
 
		return propertyRuleService.getPropertyRules(propertyRuleSearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyRule", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyRule(@RequestBody PropertyRuleDTO propertyRuleDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyRuleService.updatePropertyRule(propertyRuleDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
