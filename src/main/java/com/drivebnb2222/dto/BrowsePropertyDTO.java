package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyDTO {

	private Integer ownerId;

	private Integer propertyId;

	private Integer propertyStatus;
	
	private Integer nextOrPrevious;
}

