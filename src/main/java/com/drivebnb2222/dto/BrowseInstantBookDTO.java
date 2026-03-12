package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseInstantBookDTO {

	private Integer ownerId;

	private Integer instantBookId;

	private Integer instantBookStatus;
	
	private Integer nextOrPrevious;
}

