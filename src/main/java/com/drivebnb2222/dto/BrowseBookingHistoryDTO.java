package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseBookingHistoryDTO {

	private Integer ownerId;

	private Integer bookingHistoryId;

	private Integer bookingHistoryStatus;
	
	private Integer nextOrPrevious;
}

