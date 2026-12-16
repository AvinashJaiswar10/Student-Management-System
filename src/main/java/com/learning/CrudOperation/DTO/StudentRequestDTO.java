package com.learning.CrudOperation.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentRequestDTO {

	
	  @NotBlank(message = "Name must not be blank")
	  @Size(max = 30)
	  private String name;
	  
	  @Email(message = "Please provide a valid email")
	  @NotBlank
	  private String email;
	  
	  @NotNull(message = "Course ID is required")
	  private Long courseId;
}
