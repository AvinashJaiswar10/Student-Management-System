package com.learning.CrudOperation.Service;




import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.DTO.StudentResponseDTO;
import com.learning.CrudOperation.Entity.Course;
import com.learning.CrudOperation.Entity.Student;
import com.learning.CrudOperation.Exception.CourseNotFoundException;
import com.learning.CrudOperation.Exception.EmailAlreadyExistsException;
import com.learning.CrudOperation.Exception.StudentNotFoundException;
import com.learning.CrudOperation.Mapper.CourseMapper;
import com.learning.CrudOperation.Mapper.StudentMapper;
import com.learning.CrudOperation.Repository.CourseRepository;
import com.learning.CrudOperation.Repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {
	
	@Mock
	StudentRepository studentRepository;
	
	@Mock
	StudentMapper studentMapper;
	
	@Mock
	CourseMapper courseMapper;
	
	@Mock
	CourseRepository courseRepository;
	
	@InjectMocks
	StudentServiceImpl studentService;
	
	@InjectMocks
	CourseServiceImpl courseService;
	
	@Test
	void testGetStudentById_NotFound() {
		
		when(studentRepository.findByIdAndDeletedFalse(999L))
		.thenReturn(Optional.empty());
		
		assertThrows(StudentNotFoundException.class,
				    () -> studentService.getStudentById(999L));
		
		verify(studentMapper, never()).toResponseDTO(any());
	}
	
	@Test
	void testGetStudentById_Success() {
		
		Student student = new Student();
		student.setId(15L);
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");
		
		when(studentRepository.findByIdAndDeletedFalse(15L)).
		    thenReturn(Optional.of(student));
		
		   StudentResponseDTO response = new StudentResponseDTO();
		    response.setId(15L);
		    response.setName("Avinash");
		    response.setEmail("avinash@gmail.com");
		    
		    when(studentMapper.toResponseDTO(student)).thenReturn(response);
		    
		    StudentResponseDTO result = studentService.getStudentById(15L);
		    
		    verify(studentRepository, times(1)).findByIdAndDeletedFalse(15L);
		
		    assertEquals(15L, result.getId());
		    assertEquals("Avinash", result.getName());
		    assertEquals("avinash@gmail.com", result.getEmail());
	}
	@Test
	void testCreateStudent_Success() {
		
		StudentRequestDTO requestDTO = new StudentRequestDTO();
		requestDTO.setCourseId(1L);
		requestDTO.setName("Avinash");
		requestDTO.setEmail("avinash@gmail.com");
		
		Course course = new Course();
		 course.setId(1L);
		 course.setCourseName("Java");
		
		 when(courseRepository.findById(1L)).
		      thenReturn(Optional.of(course));
		 
		 when(studentRepository.existsByEmailIgnoreCase("avinash@gmail.com"))
		    .thenReturn(false);
		 
		 Student student = new Student();
		  student.setId(15L);
		  student.setName("Avinash");
		  student.setEmail("avinash@gmail.com");
		  student.setCourse(course);
		
		    when(studentRepository.save(any(Student.class)))
	        .thenReturn(student);
		    
		    StudentResponseDTO response = new StudentResponseDTO();
		    response.setId(15L);
		    response.setName("Avinash");
		    response.setEmail("avinash@gmail.com");
		    response.setCourse("Java");
		    
		    when(studentMapper.toResponseDTO(student))
	        .thenReturn(response);

		    StudentResponseDTO result = studentService.createStudent(requestDTO);
		    
		    verify(courseRepository, times(1)).findById(1L);
		    verify(studentRepository, times(1))
		        .existsByEmailIgnoreCase("avinash@gmail.com");
		    verify(studentRepository, times(1)).save(any(Student.class));
		    verify(studentMapper, times(1)).toResponseDTO(student);
		    
		    assertEquals(15L, result.getId());
		    assertEquals("Avinash", result.getName());
		    assertEquals("avinash@gmail.com", result.getEmail());
		    assertEquals("Java", result.getCourse());

	}
	@Test
	void testCreateStudent_CourseNotFound() {

	    // Arrange
	    StudentRequestDTO requestDTO = new StudentRequestDTO();
	    requestDTO.setCourseId(999L);
	    requestDTO.setName("Avinash");
	    requestDTO.setEmail("avinash@gmail.com");

	    when(courseRepository.findById(999L))
	            .thenReturn(Optional.empty());

	    // Act & Assert
	    CourseNotFoundException exception = assertThrows(
	            CourseNotFoundException.class,
	            () -> studentService.createStudent(requestDTO)
	    );

	    assertEquals("Please Enter Correct Course Id", exception.getMessage());

	    // Verify
	    verify(courseRepository, times(1)).findById(999L);

	    verify(studentRepository, never())
	            .existsByEmailIgnoreCase(any());

	    verify(studentRepository, never())
	            .save(any(Student.class));

	    verify(studentMapper, never())
	            .toResponseDTO(any(Student.class));
	}
	@Test
	void testdublicateEmail_CourseExists() {
		
		StudentRequestDTO requestDTO = new StudentRequestDTO();
		requestDTO.setCourseId(1L);
		requestDTO.setName("Avinash");
		requestDTO.setEmail("avinash@gmail.com");
		
		
		Course course = new Course();
		 course.setId(1L);
		 course.setCourseName("Java");
		
		 when(courseRepository.findById(1L)).
		      thenReturn(Optional.of(course));
		 
		 when(studentRepository.existsByEmailIgnoreCase("avinash@gmail.com"))
		    .thenReturn(true);
		 
		 assertThrows(EmailAlreadyExistsException.class, 
				 ()-> studentService.createStudent(requestDTO));
		 
		 verify(courseRepository, times(1)).findById(1L);
		 
		  verify(studentRepository, times(1))
	        .existsByEmailIgnoreCase("avinash@gmail.com");
		 
		 verify(studentRepository, never())
         .save(any(Student.class));
		 
		 verify(studentMapper, never())
         .toResponseDTO(any(Student.class));
	}
	@Test
	void estUpdatedStudent_Success() {
		
		 Course course = new Course();
		 course.setId(1L);
		 course.setCourseName("Java");
		
		Student student = new Student();
		student.setId(15L);
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");
		student.setCourse(course);	
		
		when(studentRepository.findByIdAndDeletedFalse(15L)).
	    thenReturn(Optional.of(student));
		
		StudentRequestDTO requestDTO = new StudentRequestDTO();
		requestDTO.setCourseId(1L);
		requestDTO.setName("Avinash Jaiswar");
		requestDTO.setEmail("avinash@gmail.com");

		when(studentRepository.existsByEmailIgnoreCaseAndIdNot(
		        "avinash@gmail.com", 15L))
		    .thenReturn(false);
		 
		 when(courseRepository.findById(1L)).
	      thenReturn(Optional.of(course));
		 
		    StudentResponseDTO response = new StudentResponseDTO();
		    response.setId(15L);
		    response.setName("Avinash Jaiswar");
		    response.setEmail("avinash@gmail.com");
		    response.setCourse("Java");
		 
		  when(studentMapper.toResponseDTO(student))
	        .thenReturn(response);
		  
		   when(studentRepository.save(any(Student.class)))
	        .thenReturn(student);
		   
		   StudentResponseDTO result =
			        studentService.updatedStudent(15L, requestDTO);
		   
		   
		   verify(courseRepository, times(1)).findById(1L);
		    verify(studentRepository, times(1))
		        .existsByEmailIgnoreCaseAndIdNot("avinash@gmail.com", 15L);
		    
		 //   verify(studentRepository, times(1)).save(any(Student.class));
		    
		    verify(studentRepository,times(1)).save(argThat(s-> 
		    s.getId().equals(15L) &&
		    s.getName().equals("Avinash Jaiswar") &&
		    s.getEmail().equals("avinash@gmail.com") &&
		    s.getCourse().getId().equals(1L)));
		    
		    verify(studentMapper, times(1)).toResponseDTO(student);
		   
		   
		    assertEquals(15L, result.getId());
		    assertEquals("Avinash Jaiswar", result.getName());
		    assertEquals("avinash@gmail.com", result.getEmail());
		    assertEquals("Java", result.getCourse());
	}
	@Test
	void testUpdatedStudent_NotFound() {
		
		when(studentRepository.findByIdAndDeletedFalse(999L)).
	    thenReturn(Optional.empty());
	
		StudentRequestDTO requestDTO = new StudentRequestDTO();
		requestDTO.setCourseId(1L);
		requestDTO.setName("Avinash Jaiswar");
		requestDTO.setEmail("avinash@gmail.com");
		
		assertThrows(StudentNotFoundException.class,
				()-> studentService.updatedStudent(999L, requestDTO));
		
		 verify(courseRepository, never()).findById(1L);
		 
		  verify(studentRepository, never())
	        .existsByEmailIgnoreCaseAndIdNot("avinash@gmail.com", 999L);
		 
		 verify(studentRepository, never())
        .save(any(Student.class));
		 
		 verify(studentMapper, never())
        .toResponseDTO(any(Student.class));
		
	}
	@Test
	void testUpdatedStudent_DuplicateEmail() {
		
		 Course course = new Course();
		 course.setId(1L);
		 course.setCourseName("Java");
		
		Student student = new Student();
		student.setId(15L);
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");
		student.setCourse(course);	
		
		when(studentRepository.findByIdAndDeletedFalse(15L)).
	    thenReturn(Optional.of(student));
		
		StudentRequestDTO requestDTO = new StudentRequestDTO();
		requestDTO.setCourseId(1L);
		requestDTO.setName("Avinash Jaiswar");
		requestDTO.setEmail("avinash@gmail.com");
		
		when(studentRepository.existsByEmailIgnoreCaseAndIdNot("avinash@gmail.com",15L)).
	    thenReturn(true);
		
		assertThrows(EmailAlreadyExistsException.class,
				()-> studentService.updatedStudent(15L, requestDTO));
		
		 verify(courseRepository, never()).findById(1L);
		 
		  verify(studentRepository, times(1))
	        .existsByEmailIgnoreCaseAndIdNot("avinash@gmail.com", 15L);
		 
		 verify(studentRepository, never())
        .save(any(Student.class));
		 
		 verify(studentMapper, never())
        .toResponseDTO(any(Student.class));
	}
	@Test
	void testUpdatedStudent_CourseNotFound() {
		
		 Course course = new Course();
		 course.setId(1L);
		 course.setCourseName("Java");
		
		Student student = new Student();
		student.setId(15L);
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");
		student.setCourse(course);	
		
		when(studentRepository.findByIdAndDeletedFalse(15L)).
	    thenReturn(Optional.of(student));
		
		StudentRequestDTO requestDTO = new StudentRequestDTO();
		requestDTO.setCourseId(2L);
		requestDTO.setName("Avinash Jaiswar");
		requestDTO.setEmail("avinash@gmail.com");
		
		when(studentRepository.existsByEmailIgnoreCaseAndIdNot("avinash@gmail.com",15L)).
	    thenReturn(false);
		
		when(courseRepository.findById(2L)).
	    thenReturn(Optional.empty());
	
		assertThrows(CourseNotFoundException.class,
				() -> studentService.updatedStudent(15L, requestDTO));
		
		 verify(courseRepository,times(1)).findById(2L);
		 
		  verify(studentRepository, times(1))
	        .existsByEmailIgnoreCaseAndIdNot("avinash@gmail.com", 15L);
		 
		 verify(studentRepository, never())
        .save(any(Student.class));
		 
		 verify(studentMapper, never())
        .toResponseDTO(any(Student.class));
		
	}
	@Test
	void deleteStudent_Success() {		
		
		Student student = new Student();
		student.setId(15L);
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");

		when(studentRepository.findByIdAndDeletedFalse(15L))
		.thenReturn(Optional.of(student));
		
		 studentService.deleteStudent(15L);
		
	    ArgumentCaptor<Student> captor =
	            ArgumentCaptor.forClass(Student.class);
	    
	     verify(studentRepository, times(1)).save(captor.capture());
		   
			 assertTrue(captor.getValue().isDeleted());
				 
	}
	@Test
	void deleteStudent_NotFound() {
		
		when(studentRepository.findByIdAndDeletedFalse(999L)).
	    thenReturn(Optional.empty());
		
		assertThrows(StudentNotFoundException.class, 
				  ()-> studentService.deleteStudent(999L));
		
		verify(studentRepository,never()).save(any(Student.class));
		
	}
}


