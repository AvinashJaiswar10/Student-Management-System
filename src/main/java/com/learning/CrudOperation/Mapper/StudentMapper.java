package com.learning.CrudOperation.Mapper;

import org.springframework.stereotype.Component;

import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.DTO.StudentResponseDTO;
import com.learning.CrudOperation.Entity.Student;

@Component
public class StudentMapper {
	
	public StudentResponseDTO toResponseDTO(Student student) {
		
		StudentResponseDTO dto = new StudentResponseDTO();
		 
		  dto.setId(student.getId());
		  dto.setName(student.getName());
		  dto.setEmail(student.getEmail());
		  dto.setCourse(student.getCourse().getCourseName());
		  
		return dto;
	}
	
	public Student toEntity(StudentRequestDTO dto) {
		
		Student student = new Student();
		
		student.setName(dto.getName());
		student.setEmail(dto.getEmail());
		
		return student;
	}

}
