package com.learning.CrudOperation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.Entity.Course;
import com.learning.CrudOperation.Entity.Student;
import com.learning.CrudOperation.Properties.CompanyProperties;
import com.learning.CrudOperation.Repository.CourseRepository;
import com.learning.CrudOperation.Repository.StudentRepository;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class CrudOperationApplicationTests {

	@Test
	void contextLoads() {
	}
	@Autowired
	ObjectMapper objectMapper;
	
	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
    private CourseRepository courseRepository;
	
	@Autowired
	private CompanyProperties companyProperties;
	
	void createStudent_Success() throws Exception{
		
		Course course = new Course();
		course.setCourseName("Java");

		Course savedCourse = courseRepository.save(course);
		
	    StudentRequestDTO requestDTO = new StudentRequestDTO();
	    requestDTO.setName("Avinash");
	    requestDTO.setEmail("avinash.integration@gmail.com");
	    requestDTO.setCourseId(savedCourse.getId());
	    
	    mockMvc.perform(post("/api/students")
	    .contentType(MediaType.APPLICATION_JSON)
	    .content(objectMapper.writeValueAsString(requestDTO))
	    		)
	    .andExpect(status().isCreated())
	    .andExpect(jsonPath("$.data.id").isNumber())
        .andExpect(jsonPath("$.data.name").value("Avinash"))
        .andExpect(jsonPath("$.data.email").value("avinash.integration@gmail.com"))
        .andExpect(jsonPath("$.data.course").value("Java"));
	    
	    Student savedStudent =
	            studentRepository.findByEmailContainingIgnoreCaseAndDeletedFalse(
	                    "avinash.integration@gmail.com");
	    
	    assertNotNull(savedStudent);
	    assertEquals("Avinash", savedStudent.getName());
	    assertEquals("Java", savedStudent.getCourse().getCourseName());
	    
	}
	
	@Test
	void createStudent_DuplicateEmail() throws Exception {
		
		Course course = new Course();
		course.setCourseName("Java");

		Course savedCourse = courseRepository.save(course);
		
		Student student = new Student();
		student.setCourse(savedCourse);
		student.setName("Avinash");
		student.setEmail("duplicate@gmail.com");
		
		studentRepository.save(student);
		
		 StudentRequestDTO requestDTO = new StudentRequestDTO();
		    requestDTO.setName("Duplicate");
		    requestDTO.setEmail("duplicate@gmail.com");
		    requestDTO.setCourseId(savedCourse.getId());
		    
		    mockMvc.perform(post("/api/students")
		    	    .contentType(MediaType.APPLICATION_JSON)
		    	    .content(objectMapper.writeValueAsString(requestDTO))
		    	    		)
		    	    .andExpect(status().isConflict())
		    	    .andExpect(jsonPath("$.success").value(false))
		    	    .andExpect(jsonPath("$.message").value("Email Already Exists"));
		    
		    Student savedStudent =
		            studentRepository.findByEmailContainingIgnoreCaseAndDeletedFalse(
		                    "duplicate@gmail.com");
		    
		    assertNotNull(savedStudent);
		    assertEquals("Avinash", savedStudent.getName());
		    assertEquals("duplicate@gmail.com", savedStudent.getEmail());
	}
	
	@Test
	void companyProperties_LoadSuccessfully() {

	    assertEquals("MyCompany", companyProperties.getName());
	    assertEquals("India", companyProperties.getLocation());
	    assertEquals("support@example.com", companyProperties.getSupportEmail());
	}

}
