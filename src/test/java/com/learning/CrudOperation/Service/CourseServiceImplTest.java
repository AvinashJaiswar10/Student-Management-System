package com.learning.CrudOperation.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.learning.CrudOperation.DTO.CourseRequestDTO;
import com.learning.CrudOperation.DTO.CourseResponseDTO;
import com.learning.CrudOperation.Entity.Course;
import com.learning.CrudOperation.Exception.CourseAlreadyExistsException;
import com.learning.CrudOperation.Exception.CourseHasEnrolledStudentsException;
import com.learning.CrudOperation.Mapper.CourseMapper;
import com.learning.CrudOperation.Repository.CourseRepository;
import com.learning.CrudOperation.Repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class CourseServiceImplTest {
	
	@Mock
	CourseRepository courseRepository;
	
	@Mock
	CourseMapper courseMapper;
	
	@Mock
	StudentRepository studentRepository;
	
	@InjectMocks
	CourseServiceImpl courseService;
	
	@Test
	void createCourse_Success() {
		
		CourseRequestDTO requestDTO  = new CourseRequestDTO();
		requestDTO.setCourseName("Java");
		
		Course course = new Course();
		course.setCourseName(requestDTO.getCourseName());
		
		when(courseRepository.existsByCourseNameIgnoreCase("Java"))
		.thenReturn(false);
		
		 when(courseRepository.save(any(Course.class)))
	        .thenReturn(course);
		   
		   CourseResponseDTO response =new CourseResponseDTO();
		   response.setId(1L);
		   response.setCourseName("Java");
		   
		   when(courseMapper.toResponseDTO(course))
	        .thenReturn(response);
		   
		   CourseResponseDTO dto = courseService.createCourse(requestDTO);
		   
		    assertEquals("Java", dto.getCourseName());
		    
		    verify(courseRepository, times(1))
		    .existsByCourseNameIgnoreCase("Java");

		    verify(courseRepository, times(1))
		    .save(any(Course.class));

		     verify(courseMapper, times(1))
		    .toResponseDTO(course);
	}
	@Test
	void createCourse_DuplicateName() {
		
		CourseRequestDTO requestDTO  = new CourseRequestDTO();
		requestDTO.setCourseName("Java");
		
		when(courseRepository.existsByCourseNameIgnoreCase("Java"))
		.thenReturn(true);
		
		assertThrows(CourseAlreadyExistsException.class,
				()-> courseService.createCourse(requestDTO));
		
		 verify(courseRepository, times(1))
		    .existsByCourseNameIgnoreCase("Java");

		    verify(courseRepository, never())
		    .save(any(Course.class));

		     verify(courseMapper, never())
		    .toResponseDTO(any(Course.class));
		
	}
	@Test
	void getAllCourses_Success() {

	    // Create Course 1
	    Course course1 = new Course();
	    course1.setCourseName("Java");

	    // Create Course 2
	    Course course2 = new Course();
	    course2.setCourseName("Python");

	    List<Course> courses = Arrays.asList(course1, course2);

	    // Prepare response DTOs
	    CourseResponseDTO response1 = new CourseResponseDTO();
	    response1.setId(1L);
	    response1.setCourseName("Java");

	    CourseResponseDTO response2 = new CourseResponseDTO();
	    response2.setId(2L);
	    response2.setCourseName("Python");

	    // Mock repository
	    when(courseRepository.findAll()).thenReturn(courses);

	    // Mock mapper
	    when(courseMapper.toResponseDTO(course1)).thenReturn(response1);
	    when(courseMapper.toResponseDTO(course2)).thenReturn(response2);

	    // Call service method
	    List<CourseResponseDTO> result = courseService.getAllCourses();

	    // Verify method calls
	    verify(courseRepository, times(1)).findAll();
	    verify(courseMapper, times(1)).toResponseDTO(course1);
	    verify(courseMapper, times(1)).toResponseDTO(course2);

	    // Verify response
	    assertEquals(2, result.size());
	    assertEquals("Java", result.get(0).getCourseName());
	    assertEquals("Python", result.get(1).getCourseName());
	}
	
	@Test
	void getAllCourses_Empty() {

	    // Mock repository to return an empty list
	    when(courseRepository.findAll())
	        .thenReturn(Collections.emptyList());

	    // Call service method
	    List<CourseResponseDTO> result = courseService.getAllCourses();

	    // Verify repository call
	    verify(courseRepository, times(1)).findAll();

	    // Mapper should never be called
	    verify(courseMapper, never())
	        .toResponseDTO(any(Course.class));

	    // Verify response
	    assertNotNull(result);
	    assertTrue(result.isEmpty());
	}
	
	@Test
	void getCourseById_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");

	    CourseResponseDTO response = new CourseResponseDTO();
	    response.setId(1L);
	    response.setCourseName("Java");

	    when(courseRepository.findById(1L))
	        .thenReturn(Optional.of(course));

	    when(courseMapper.toResponseDTO(course))
	        .thenReturn(response);

	    CourseResponseDTO result = courseService.getCourseById(1L);

	    verify(courseRepository, times(1)).findById(1L);
	    verify(courseMapper, times(1)).toResponseDTO(course);

	    assertEquals("Java", result.getCourseName());
	}

	@Test
	void getCourseById_NotFound() {

	    when(courseRepository.findById(999L))
	        .thenReturn(Optional.empty());

	    assertThrows(RuntimeException.class,
	        () -> courseService.getCourseById(999L));

	    verify(courseRepository, times(1)).findById(999L);

	    verify(courseMapper, never())
	        .toResponseDTO(any(Course.class));
	}
	
	@Test
	void updateCourse_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");

	    CourseRequestDTO request = new CourseRequestDTO();
	    request.setCourseName("Spring Boot");

	    CourseResponseDTO response = new CourseResponseDTO();
	    response.setId(1L);
	    response.setCourseName("Spring Boot");

	    when(courseRepository.findById(1L))
	        .thenReturn(Optional.of(course));

	    when(courseRepository.existsByCourseNameIgnoreCaseAndIdNot("Spring Boot", 1L))
	        .thenReturn(false);

	    when(courseRepository.save(any(Course.class)))
	        .thenReturn(course);

	    when(courseMapper.toResponseDTO(course))
	        .thenReturn(response);

	    CourseResponseDTO result = courseService.updateCourse(1L, request);

	    verify(courseRepository, times(1)).findById(1L);

	    verify(courseRepository, times(1))
	        .existsByCourseNameIgnoreCaseAndIdNot("Spring Boot", 1L);

	    verify(courseRepository, times(1)).save(course);

	    verify(courseMapper, times(1)).toResponseDTO(course);

	    assertEquals("Spring Boot", result.getCourseName());
	}
	
	@Test
	void updateCourse_NotFound() {

	    CourseRequestDTO request = new CourseRequestDTO();
	    request.setCourseName("Spring Boot");

	    when(courseRepository.findById(999L))
	        .thenReturn(Optional.empty());

	    assertThrows(RuntimeException.class,
	        () -> courseService.updateCourse(999L, request));

	    verify(courseRepository, times(1)).findById(999L);

	    verify(courseRepository, never())
	        .save(any(Course.class));

	    verify(courseMapper, never())
	        .toResponseDTO(any(Course.class));
	}
	
	@Test
	void updateCourse_DuplicateName() {

	    Course course = new Course();
	    course.setCourseName("Java");

	    CourseRequestDTO request = new CourseRequestDTO();
	    request.setCourseName("Python");

	    when(courseRepository.findById(1L))
	        .thenReturn(Optional.of(course));

	    when(courseRepository.existsByCourseNameIgnoreCaseAndIdNot("Python", 1L))
	        .thenReturn(true);

	    assertThrows(CourseAlreadyExistsException.class,
	        () -> courseService.updateCourse(1L, request));

	    verify(courseRepository, times(1)).findById(1L);

	    verify(courseRepository, times(1))
	        .existsByCourseNameIgnoreCaseAndIdNot("Python", 1L);

	    verify(courseRepository, never())
	        .save(any(Course.class));

	    verify(courseMapper, never())
	        .toResponseDTO(any(Course.class));
	}
	
	@Test
	void deleteCourse_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");

	    when(courseRepository.findById(1L))
	        .thenReturn(Optional.of(course));

	    when(studentRepository.existsByCourse_Id(1L))
	        .thenReturn(false);

	    courseService.deleteCourse(1L);

	    verify(courseRepository, times(1)).findById(1L);

	    verify(studentRepository, times(1))
	        .existsByCourse_Id(1L);

	    verify(courseRepository, times(1)).delete(course);
	}
	
	@Test
	void deleteCourse_NotFound() {

	    when(courseRepository.findById(999L))
	        .thenReturn(Optional.empty());

	    assertThrows(RuntimeException.class,
	        () -> courseService.deleteCourse(999L));

	    verify(courseRepository, times(1)).findById(999L);

	    verify(studentRepository, never())
	        .existsByCourse_Id(anyLong());

	    verify(courseRepository, never())
	        .delete(any(Course.class));
	}
	
	@Test
	void deleteCourse_HasEnrolledStudents() {

	    Course course = new Course();
	    course.setCourseName("Java");

	    when(courseRepository.findById(1L))
	        .thenReturn(Optional.of(course));

	    when(studentRepository.existsByCourse_Id(1L))
	        .thenReturn(true);

	    assertThrows(CourseHasEnrolledStudentsException.class,
	        () -> courseService.deleteCourse(1L));

	    verify(courseRepository, times(1)).findById(1L);

	    verify(studentRepository, times(1))
	        .existsByCourse_Id(1L);

	    verify(courseRepository, never())
	        .delete(any(Course.class));
	}
}
