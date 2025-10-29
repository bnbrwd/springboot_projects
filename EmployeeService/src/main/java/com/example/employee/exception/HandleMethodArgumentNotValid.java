package com.example.employee.exception;

import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class HandleMethodArgumentNotValid extends RuntimeException {
	
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
	        org.springframework.web.bind.MethodArgumentNotValidException ex,
	        org.springframework.http.HttpHeaders headers,
	        org.springframework.http.HttpStatusCode status,
	        org.springframework.web.context.request.WebRequest request) {

	    Map<String, String> fieldErrors = new HashMap<>();

	    ex.getBindingResult().getFieldErrors().forEach(error -> {
	        fieldErrors.put(error.getField(), error.getDefaultMessage());
	    });

	    Map<String, Object> body = new LinkedHashMap<>();
	    body.put("timestamp", new Date());
	    body.put("status", HttpStatus.BAD_REQUEST.value());
	    body.put("error", "Validation Failed");
	    body.put("details", fieldErrors);

	    return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}

}
