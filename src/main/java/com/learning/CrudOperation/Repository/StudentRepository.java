package com.learning.CrudOperation.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.learning.CrudOperation.DTO.StudentProjectionDTO;
import com.learning.CrudOperation.Entity.Student;
import com.learning.CrudOperation.Projection.StudentProjection;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>, JpaSpecificationExecutor<Student> {
  
	
	List<Student> findByNameContainingIgnoreCaseAndDeletedFalse(String name);
	
	List<Student> findByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(String course);
	
	Student findByEmailContainingIgnoreCaseAndDeletedFalse(String email);
	
	List<Student> findByNameContainingIgnoreCaseAndCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(
	        String name, String course);
	
	Page<Student> findByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(String course,Pageable pageable);
	
	Page<Student>  findByNameContainingIgnoreCaseAndCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(
	        String name, String course, Pageable pageable);
	
	@Query("Select s From  Student s Where Lower(s.course.courseName) = Lower(:course) And s.deleted = false")
	List<Student> findStudentsByCourse_CourseNameIgnoreCaseAndDeletedFalse(@Param("course") String course);
	
	@Query("Select s From  Student s Where LOWER(s.course.courseName) LIKE LOWER(CONCAT('%', :course, '%')) And s.deleted = false")
	List<Student> findStudentsByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(@Param("course") String course);
	
	boolean existsByEmailIgnoreCase(String email);
	
	boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
	
	@Query("Select s From Student s Join Fetch s.course where s.deleted = false")
	List<Student> findAllStudentsWithCoursesAndDeletedFalse();
	
	@Query("Select s From Student s Where s.deleted = false")
	@EntityGraph(attributePaths = {"course"})
	List<Student> findAllStudentsUsingEntityGraphAndDeletedFalse();
	
	List<StudentProjection> findAllProjectedByAndDeletedFalse();
	
	@Query("SELECT NEW com.learning.CrudOperation.DTO.StudentProjectionDTO(s.name, s.email, s.course.courseName) "
		     + "FROM Student s JOIN s.course Where s.deleted =false")
		List<StudentProjectionDTO> findAllStudentsUsingClassProjectionAndDeletedFalse();

	boolean existsByCourse_Id(Long courseId);
	
	boolean existsByCourse_IdAndDeletedFalse(Long courseId);
	
	List<Student> findAllByIdIn(List<Long> ids);
	
	List<Student> findByDeletedFalse();
	
	Optional<Student> findByIdAndDeletedFalse(Long id);
	
	List<Student> findAllByIdInAndDeletedFalse(List<Long> ids);
	
	Page<Student> findByDeletedFalse(Pageable pageable);
	
}
