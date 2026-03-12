package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCleaningFeeDTO {

	private Integer ownerId;

	private Integer cleaningFeeId;

	private Integer cleaningFeeStatus;
	
	private Integer nextOrPrevious;
}

