package com.example.employee.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.example.employee.dto.ErrorDetails;


//@ControllerAdvice
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
		
	//handle specific exception
		@ExceptionHandler(ResourceNotFoundException.class)
		public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException exception, WebRequest webRequest){
			ErrorDetails errorDetails = new ErrorDetails(new Date(), exception.getMessage(), webRequest.getDescription(false));
			//not going to send whole web request to the client we only send the url so here taken as false
			
			return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
		}
		
		
		
		@ExceptionHandler(Exception.class)
		public ResponseEntity<ErrorDetails> handleInternalServerException(Exception exception, WebRequest webRequest){
			System.out.print("aaa---------------------"+exception.getMessage());
			ErrorDetails errorDetails = new ErrorDetails(new Date(), exception.getMessage(), webRequest.getDescription(true));
			//not going to send whole web request to the client we only send the url so here taken as false
			
			return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
		}

}
