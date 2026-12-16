package com.learning.CrudOperation.Mapper;

import org.springframework.stereotype.Component;

import com.learning.CrudOperation.DTO.CourseResponseDTO;
import com.learning.CrudOperation.Entity.Course;

@Component
public class CourseMapper {

	  public CourseResponseDTO toResponseDTO(Course course) {
		  
		  CourseResponseDTO dto = new CourseResponseDTO();
		  
		  dto.setId(course.getId());
		  dto.setCourseName(course.getCourseName());
		  
		  return dto;
	  }
}
