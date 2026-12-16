package com.learning.CrudOperation.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentPatchRequestDTO {
	
	@Size(max = 30)
	private String name;
	
	@Email
	private String email;
	
	private Long courseId;
}
