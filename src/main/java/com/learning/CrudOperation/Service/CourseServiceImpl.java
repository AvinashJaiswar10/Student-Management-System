package com.learning.CrudOperation.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.CrudOperation.DTO.CourseRequestDTO;
import com.learning.CrudOperation.DTO.CourseResponseDTO;
import com.learning.CrudOperation.Entity.Course;
import com.learning.CrudOperation.Exception.CourseAlreadyExistsException;
import com.learning.CrudOperation.Exception.CourseHasEnrolledStudentsException;
import com.learning.CrudOperation.Exception.CourseNotFoundException;
import com.learning.CrudOperation.Mapper.CourseMapper;
import com.learning.CrudOperation.Repository.CourseRepository;
import com.learning.CrudOperation.Repository.StudentRepository;

@Service
public class CourseServiceImpl implements CourseService{
	
	public final CourseRepository courseRepository;
	public final CourseMapper courseMapper;
	public final StudentRepository studentRepository;
	
     public CourseServiceImpl(CourseRepository courseRepository, CourseMapper courseMapper, StudentRepository studentRepository) {
    	 
    	 this.courseRepository = courseRepository;
    	 this.courseMapper = courseMapper;
    	 this.studentRepository = studentRepository;
     }

	@Override
	public CourseResponseDTO createCourse(CourseRequestDTO dto) {
		
		 Course course = new Course();
		 course.setCourseName(dto.getCourseName());

		 boolean checkCourse = courseRepository.existsByCourseNameIgnoreCase(course.getCourseName());
		 
		 if(checkCourse) {
			 throw new CourseAlreadyExistsException("Course Name Already Exists");
		 }
	
	     Course savedCourse = courseRepository.save(course);
		
		return courseMapper.toResponseDTO(savedCourse);
	}

	@Override
	public List<CourseResponseDTO> getAllCourses() {
		
		 List<Course> allCourse =  courseRepository.findAll();
		 
		 List<CourseResponseDTO> responseList = new ArrayList<CourseResponseDTO>();
		 
		 for(Course course : allCourse) {
			 
			 responseList.add(courseMapper.toResponseDTO(course));
		 }
		
		return responseList;
	}

	@Override
	public CourseResponseDTO getCourseById(Long id) {
		 
      Course course = courseRepository.findById(id).
    		          orElseThrow(() -> new CourseNotFoundException("Course Not Found"));
		
		return courseMapper.toResponseDTO(course);
	}

	@Override
	public CourseResponseDTO updateCourse(Long id, CourseRequestDTO dto) {
		
		 Course course = courseRepository.findById(id).
		          orElseThrow(() -> new CourseNotFoundException("Course Not Found"));
		 
		 boolean checkCourse = courseRepository.existsByCourseNameIgnoreCaseAndIdNot(dto.getCourseName(), id) ;
		
		  if(checkCourse) {
			  
			  throw new CourseAlreadyExistsException("Course Name Already Exists");
		  }
		course.setCourseName(dto.getCourseName());
		
		Course updatedCourse = courseRepository.save(course);
		
		return courseMapper.toResponseDTO(updatedCourse);
	}

	@Override
	public void deleteCourse(Long id) {
		
		 Course course = courseRepository.findById(id).
		          orElseThrow(() -> new CourseNotFoundException("Course Not Found"));
		 
		 if(studentRepository.existsByCourse_Id(id)) {
			 throw new CourseHasEnrolledStudentsException("Cannot delete course because students are enrolled in it");
		 }
			
		 courseRepository.delete(course);
		 
	}
}
