package com.drivebnb2222.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.drivebnb2222.domain.BookingHistory;
import com.drivebnb2222.dto.BookingHistoryDTO;
import com.drivebnb2222.dto.BookingHistorySearchDTO;
import com.drivebnb2222.dto.BookingHistoryPageDTO;
import com.drivebnb2222.dto.BookingHistoryConvertCriteriaDTO;
import com.drivebnb2222.service.GenericService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BookingHistoryService extends GenericService<BookingHistory, Integer> {

	List<BookingHistory> findAll();

	ResultDTO addBookingHistory(BookingHistoryDTO bookingHistoryDTO, RequestDTO requestDTO);

	ResultDTO updateBookingHistory(BookingHistoryDTO bookingHistoryDTO, RequestDTO requestDTO);

    Page<BookingHistory> getAllBookingHistorys(Pageable pageable);

    Page<BookingHistory> getAllBookingHistorys(Specification<BookingHistory> spec, Pageable pageable);

	ResponseEntity<BookingHistoryPageDTO> getBookingHistorys(BookingHistorySearchDTO bookingHistorySearchDTO);
	
	List<BookingHistoryDTO> convertBookingHistorysToBookingHistoryDTOs(List<BookingHistory> bookingHistorys, BookingHistoryConvertCriteriaDTO convertCriteria);

	BookingHistoryDTO getBookingHistoryDTOById(Integer bookingHistoryId);



	
}
