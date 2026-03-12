package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyRuleDTO {

	private Integer ownerId;

	private Integer propertyRuleId;

	private Integer propertyRuleStatus;
	
	private Integer nextOrPrevious;
}

