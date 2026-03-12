package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTravelCreditDTO {

	private Integer ownerId;

	private Integer travelCreditId;

	private Integer travelCreditStatus;
	
	private Integer nextOrPrevious;
}

