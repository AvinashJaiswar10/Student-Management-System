package com.learning.CrudOperation.DTO;

import lombok.Data;

@Data
public class StudentResponseDTO {
 
	  private Long id;
	  
	  private String name;
	  
	  private String email;
	  
	  private String course;
}
