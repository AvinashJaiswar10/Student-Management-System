package com.learning.CrudOperation.Service;

import java.util.List;

import com.learning.CrudOperation.DTO.CourseRequestDTO;
import com.learning.CrudOperation.DTO.CourseResponseDTO;

public interface CourseService {
	
    CourseResponseDTO createCourse(CourseRequestDTO dto);
    
    List<CourseResponseDTO> getAllCourses();
    
    CourseResponseDTO getCourseById(Long id);
    
    CourseResponseDTO updateCourse(Long id, CourseRequestDTO dto);
    
    void deleteCourse(Long id);

}
