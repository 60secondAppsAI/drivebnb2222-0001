package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReservationDTO {

	private Integer ownerId;

	private Integer reservationId;

	private Integer reservationStatus;
	
	private Integer nextOrPrevious;
}

