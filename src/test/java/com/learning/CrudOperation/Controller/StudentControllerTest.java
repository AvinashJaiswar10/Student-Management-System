package com.learning.CrudOperation.Controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.eq;

import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.DTO.StudentResponseDTO;
import com.learning.CrudOperation.Exception.StudentNotFoundException;
import com.learning.CrudOperation.Service.StudentService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(
	    controllers = StudentController.class,
	    properties = {"app.jpa-auditing.enabled=false"}
	)
public class StudentControllerTest {
	
	@Autowired
	private MockMvc mockMvc;
	
	@MockitoBean
	private StudentService studentService;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@Test
	void getStudentById_Success() throws Exception{
		
		    StudentResponseDTO response = new StudentResponseDTO();
		    response.setId(1L);
		    response.setName("Rahul");
		    response.setEmail("rahul@gmail.com");
		    response.setCourse("Java");
		    
		    when(studentService.getStudentById(1L))
	        .thenReturn(response);
		    
		    mockMvc.perform(get("/api/students/1"))
	        .andExpect(status().isOk())
	        .andExpect(jsonPath("$.data.id").value(1))
	        .andExpect(jsonPath("$.data.name").value("Rahul"))
	        .andExpect(jsonPath("$.data.email").value("rahul@gmail.com"))
	        .andExpect(jsonPath("$.data.course").value("Java"));

	    verify(studentService, times(1)).getStudentById(1L);
	}
	
	@Test
	void getStudentById_NotFound() throws Exception{
		
		 StudentResponseDTO response = new StudentResponseDTO();
		    response.setId(1L);
		    response.setName("Rahul");
		    response.setEmail("rahul@gmail.com");
		    response.setCourse("Java");
		    
		    when(studentService.getStudentById(999L))
		    .thenThrow(new StudentNotFoundException("Student Not Found"));
		 
		 mockMvc.perform(get("/api/students/999"))
	        .andExpect(status().isNotFound());
		 
		 verify(studentService, times(1)).getStudentById(999L);
	}
    @Test
	void createStudent_Success() throws Exception {
		
    	StudentRequestDTO requestDTO = new StudentRequestDTO();
    	requestDTO.setCourseId(1L);
    	requestDTO.setName("Rahul");
    	requestDTO.setEmail("rahul@gmail.com");

    	 StudentResponseDTO response = new StudentResponseDTO();
		    response.setId(1L);
		    response.setName(requestDTO.getName());
		    response.setEmail(requestDTO.getEmail());
		    response.setCourse("Java");
		    
		    when(studentService.createStudent(any(StudentRequestDTO.class)))
	        .thenReturn(response);
		    
		    mockMvc.perform(post("/api/students")
		    .contentType(MediaType.APPLICATION_JSON)
		    .content(objectMapper.writeValueAsString(requestDTO))
		    )
		    .andExpect(status().isCreated())
		    .andExpect(jsonPath("$.data.id").value(1))
	        .andExpect(jsonPath("$.data.name").value("Rahul"))
	        .andExpect(jsonPath("$.data.email").value("rahul@gmail.com"))
	        .andExpect(jsonPath("$.data.course").value("Java"));
		    
		    verify(studentService, times(1)).createStudent(requestDTO);
	}
    
    @Test
    void createStudent_InvalidRequest() throws Exception {

        StudentRequestDTO requestDTO = new StudentRequestDTO();

        requestDTO.setName("");
        requestDTO.setEmail("invalid-email");
        requestDTO.setCourseId(1L);

        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO))
        )
        .andExpect(status().isBadRequest());

        verify(studentService, never())
                .createStudent(any(StudentRequestDTO.class));
    }
    
    @Test
    void updateStudent_Success() throws Exception {

        StudentRequestDTO requestDTO = new StudentRequestDTO();
        requestDTO.setName("Rahul Updated");
        requestDTO.setEmail("rahulupdated@gmail.com");
        requestDTO.setCourseId(1L);

        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setName("Rahul Updated");
        response.setEmail("rahulupdated@gmail.com");
        response.setCourse("Java");

        when(studentService.updatedStudent(eq(1L), any(StudentRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(put("/api/students/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO))
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.data.id").value(1))
        .andExpect(jsonPath("$.data.name").value("Rahul Updated"))
        .andExpect(jsonPath("$.data.email").value("rahulupdated@gmail.com"))
        .andExpect(jsonPath("$.data.course").value("Java"));

        verify(studentService, times(1))
                .updatedStudent(eq(1L), any(StudentRequestDTO.class));
    }
    
    @Test
    void deleteStudent_Success() throws Exception {

        doNothing().when(studentService).deleteStudent(1L);

        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isOk());

        verify(studentService, times(1)).deleteStudent(1L);
    }
    
    @Test
    void deleteStudent_NotFound() throws Exception {

        doThrow(new StudentNotFoundException("Student Not Found"))
                .when(studentService).deleteStudent(999L);

        mockMvc.perform(delete("/api/students/999"))
                .andExpect(status().isNotFound());

        verify(studentService, times(1)).deleteStudent(999L);
    }
}
