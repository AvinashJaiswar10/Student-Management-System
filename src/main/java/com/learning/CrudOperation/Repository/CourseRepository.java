package com.learning.CrudOperation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.CrudOperation.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{
	
	boolean existsByCourseNameIgnoreCase(String courseName);
	
	boolean existsByCourseNameIgnoreCaseAndIdNot(String courseName, Long id);
	
	
	
	

}
