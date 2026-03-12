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

import com.drivebnb2222.domain.Rating;
import com.drivebnb2222.dto.RatingDTO;
import com.drivebnb2222.dto.RatingSearchDTO;
import com.drivebnb2222.dto.RatingPageDTO;
import com.drivebnb2222.service.RatingService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/rating")
@RestController
public class RatingController {

	private final static Logger logger = LoggerFactory.getLogger(RatingController.class);

	@Autowired
	RatingService ratingService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Rating> getAll() {

		List<Rating> ratings = ratingService.findAll();
		
		return ratings;	
	}

	@GetMapping(value = "/{ratingId}")
	@ResponseBody
	public RatingDTO getRating(@PathVariable Integer ratingId) {
		
		return (ratingService.getRatingDTOById(ratingId));
	}

 	@RequestMapping(value = "/addRating", method = RequestMethod.POST)
	public ResponseEntity<?> addRating(@RequestBody RatingDTO ratingDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = ratingService.addRating(ratingDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/ratings")
	public ResponseEntity<RatingPageDTO> getRatings(RatingSearchDTO ratingSearchDTO) {
 
		return ratingService.getRatings(ratingSearchDTO);
	}	

	@RequestMapping(value = "/updateRating", method = RequestMethod.POST)
	public ResponseEntity<?> updateRating(@RequestBody RatingDTO ratingDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = ratingService.updateRating(ratingDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
