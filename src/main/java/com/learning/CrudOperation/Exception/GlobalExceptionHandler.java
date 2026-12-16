package com.learning.CrudOperation.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.learning.CrudOperation.DTO.ApiResponseDTO;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	 @ExceptionHandler(StudentNotFoundException.class)
	 public ResponseEntity<ApiResponseDTO<Void>> studentNotFound(StudentNotFoundException exception){
		 
		 ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		 (false,
				 exception.getMessage(),
		  null);
		 
		 return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.NOT_FOUND);
	 }
	 
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	 public ResponseEntity<ApiResponseDTO<Map<String , String>>> validateArgument(MethodArgumentNotValidException exception){
		 
		 Map<String , String> map = new HashMap<String, String>();
		       
		       for(FieldError error :  exception.getBindingResult().getFieldErrors()) {
		    	   
		    	   map.put(error.getField(), error.getDefaultMessage());
		       }
		       
		  ApiResponseDTO<Map<String, String>> response = new ApiResponseDTO<Map<String,String>>
		  (false, 
           "Please provide all required information",
           map);
		 
		 return new ResponseEntity<ApiResponseDTO<Map<String , String>>>(response,HttpStatus.BAD_REQUEST);
	 }
	 
	 @ExceptionHandler(EmailAlreadyExistsException.class)
	 public ResponseEntity<ApiResponseDTO<Void>> emailAlreadyExists(EmailAlreadyExistsException exception){
		 
		 ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		 (false,
		  exception.getMessage(), null);
		 
		 return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.CONFLICT);
	 }
	 
	 @ExceptionHandler(CourseAlreadyExistsException.class)
	 public ResponseEntity<ApiResponseDTO<Void>> courseAlreadyExists(CourseAlreadyExistsException exception){
		 
		 ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		 (false,
		  exception.getMessage(), null);
		 
		 return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.CONFLICT);
		 
	 }
	 
	 @ExceptionHandler(CourseHasEnrolledStudentsException.class)
	 public ResponseEntity<ApiResponseDTO<Void>> courseHasEnrolledStudents(CourseHasEnrolledStudentsException exception){
		 
		 ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		 (false,
		  exception.getMessage(), null);
		 
		 return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.CONFLICT);
		 
	 }
	 
	 @ExceptionHandler(CourseNotFoundException.class)
	 public ResponseEntity<ApiResponseDTO<Void>> courseNotFound(CourseNotFoundException exception){
		 
		 ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		 (false,
		  exception.getMessage(), null);
		 
		 return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.NOT_FOUND);
		 
	 }
	 
	 @ExceptionHandler(IllegalArgumentException.class)
	 public ResponseEntity<ApiResponseDTO<Void>> handleIllegalArgumentException(IllegalArgumentException exception) {

	     ApiResponseDTO<Void> response = new ApiResponseDTO<>
	     (false,
	             exception.getMessage(),null);

	     return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	 }
}
