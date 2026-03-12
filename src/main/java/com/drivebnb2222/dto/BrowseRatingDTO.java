package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseRatingDTO {

	private Integer ownerId;

	private Integer ratingId;

	private Integer ratingStatus;
	
	private Integer nextOrPrevious;
}

