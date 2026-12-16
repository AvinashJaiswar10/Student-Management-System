package com.learning.CrudOperation.DTO;

import lombok.Data;

@Data
public class ApiResponseDTO<T> {

	  private Boolean success;
	  
	  private String message;
	  
	  private T data;

	  public ApiResponseDTO(Boolean success, String message, T data) {
		super();
		this.success = success;
		this.message = message;
		this.data = data;
	  }
	  
	  
}
