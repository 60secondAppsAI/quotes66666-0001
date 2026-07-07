package com.quotes66666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePromotionDTO {

	private Integer ownerId;

	private Integer promotionId;

	private Integer promotionStatus;
	
	private Integer nextOrPrevious;
}

