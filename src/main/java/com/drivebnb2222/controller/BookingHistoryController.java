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

import com.drivebnb2222.domain.BookingHistory;
import com.drivebnb2222.dto.BookingHistoryDTO;
import com.drivebnb2222.dto.BookingHistorySearchDTO;
import com.drivebnb2222.dto.BookingHistoryPageDTO;
import com.drivebnb2222.service.BookingHistoryService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/bookingHistory")
@RestController
public class BookingHistoryController {

	private final static Logger logger = LoggerFactory.getLogger(BookingHistoryController.class);

	@Autowired
	BookingHistoryService bookingHistoryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<BookingHistory> getAll() {

		List<BookingHistory> bookingHistorys = bookingHistoryService.findAll();
		
		return bookingHistorys;	
	}

	@GetMapping(value = "/{bookingHistoryId}")
	@ResponseBody
	public BookingHistoryDTO getBookingHistory(@PathVariable Integer bookingHistoryId) {
		
		return (bookingHistoryService.getBookingHistoryDTOById(bookingHistoryId));
	}

 	@RequestMapping(value = "/addBookingHistory", method = RequestMethod.POST)
	public ResponseEntity<?> addBookingHistory(@RequestBody BookingHistoryDTO bookingHistoryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookingHistoryService.addBookingHistory(bookingHistoryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/bookingHistorys")
	public ResponseEntity<BookingHistoryPageDTO> getBookingHistorys(BookingHistorySearchDTO bookingHistorySearchDTO) {
 
		return bookingHistoryService.getBookingHistorys(bookingHistorySearchDTO);
	}	

	@RequestMapping(value = "/updateBookingHistory", method = RequestMethod.POST)
	public ResponseEntity<?> updateBookingHistory(@RequestBody BookingHistoryDTO bookingHistoryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookingHistoryService.updateBookingHistory(bookingHistoryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
