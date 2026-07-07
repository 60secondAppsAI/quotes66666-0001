package com.quotes66666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseEventLogDTO {

	private Integer ownerId;

	private Integer eventLogId;

	private Integer eventLogStatus;
	
	private Integer nextOrPrevious;
}

