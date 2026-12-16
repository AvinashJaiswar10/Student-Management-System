package com.learning.CrudOperation.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentProjectionDTO {
	
	private String name;
	private String email;
	private String courseName;

}
