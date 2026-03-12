package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseExperienceDTO {

	private Integer ownerId;

	private Integer experienceId;

	private Integer experienceStatus;
	
	private Integer nextOrPrevious;
}

