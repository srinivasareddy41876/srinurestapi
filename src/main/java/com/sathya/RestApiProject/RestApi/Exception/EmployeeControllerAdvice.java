package com.sathya.RestApiProject.RestApi.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.RestApiProject.RestApi.Module.ApiErrorResponse;

@RestControllerAdvice

public class EmployeeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleNotFound(EmployeeNotFoundException ex)
	{
		ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
		
		apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDatetime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				             .header("error info", "the employee not found")
	                         .body(apiErrorResponse);	
		
		
		
		
	}
	
	
	
	
	
	
}



