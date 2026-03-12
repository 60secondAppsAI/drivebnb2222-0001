package com.drivebnb2222.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseWishListDTO {

	private Integer ownerId;

	private Integer wishListId;

	private Integer wishListStatus;
	
	private Integer nextOrPrevious;
}

