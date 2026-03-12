package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyImageDTO {

	private Integer ownerId;

	private Integer propertyImageId;

	private Integer propertyImageStatus;
	
	private Integer nextOrPrevious;
}

