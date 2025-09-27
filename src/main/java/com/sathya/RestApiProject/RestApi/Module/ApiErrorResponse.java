package com.sathya.RestApiProject.RestApi.Module;

import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data 
@AllArgsConstructor
@NoArgsConstructor

public class ApiErrorResponse {
	
	
	private String message;
	private LocalDateTime datetime;
	private int statuscode;
	

}


