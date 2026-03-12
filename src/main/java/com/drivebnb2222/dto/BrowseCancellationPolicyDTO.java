package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCancellationPolicyDTO {

	private Integer ownerId;

	private Integer cancellationPolicyId;

	private Integer cancellationPolicyStatus;
	
	private Integer nextOrPrevious;
}

