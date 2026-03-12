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

import com.drivebnb2222.domain.InstantBook;
import com.drivebnb2222.dto.InstantBookDTO;
import com.drivebnb2222.dto.InstantBookSearchDTO;
import com.drivebnb2222.dto.InstantBookPageDTO;
import com.drivebnb2222.service.InstantBookService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/instantBook")
@RestController
public class InstantBookController {

	private final static Logger logger = LoggerFactory.getLogger(InstantBookController.class);

	@Autowired
	InstantBookService instantBookService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<InstantBook> getAll() {

		List<InstantBook> instantBooks = instantBookService.findAll();
		
		return instantBooks;	
	}

	@GetMapping(value = "/{instantBookId}")
	@ResponseBody
	public InstantBookDTO getInstantBook(@PathVariable Integer instantBookId) {
		
		return (instantBookService.getInstantBookDTOById(instantBookId));
	}

 	@RequestMapping(value = "/addInstantBook", method = RequestMethod.POST)
	public ResponseEntity<?> addInstantBook(@RequestBody InstantBookDTO instantBookDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = instantBookService.addInstantBook(instantBookDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/instantBooks")
	public ResponseEntity<InstantBookPageDTO> getInstantBooks(InstantBookSearchDTO instantBookSearchDTO) {
 
		return instantBookService.getInstantBooks(instantBookSearchDTO);
	}	

	@RequestMapping(value = "/updateInstantBook", method = RequestMethod.POST)
	public ResponseEntity<?> updateInstantBook(@RequestBody InstantBookDTO instantBookDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = instantBookService.updateInstantBook(instantBookDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
