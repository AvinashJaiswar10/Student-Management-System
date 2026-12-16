package com.learning.CrudOperation.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CourseRequestDTO {

	  @NotBlank
	  @Size(max = 20)
	  private String courseName;
}
