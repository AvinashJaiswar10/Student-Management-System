package com.learning.CrudOperation.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.learning.CrudOperation.DTO.StudentPatchRequestDTO;
import com.learning.CrudOperation.DTO.StudentProjectionDTO;
import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.DTO.StudentResponseDTO;
import com.learning.CrudOperation.Projection.StudentProjection;

public interface StudentService {
	
	StudentResponseDTO createStudent(StudentRequestDTO dto);
	
	List<StudentResponseDTO> getAllStudents();
	
	StudentResponseDTO getStudentById(Long id);
	
	StudentResponseDTO updatedStudent(Long id, StudentRequestDTO studentDetails);
	
	void deleteStudent(Long id);
	
	Page<StudentResponseDTO> getAllStudents(Pageable pageable); 
	
	List<StudentResponseDTO> searchStudentsByName(String name);
	
	List<StudentResponseDTO> searchStudentsByCourse(String course);
	
	StudentResponseDTO searchStudentByEmail(String email);
	
	List<StudentResponseDTO> searchStundetsByNameAndCourse(String name, String course);
	
	Page<StudentResponseDTO> searchStudentsByCourse(String course, Pageable pageable);
	
	Page<StudentResponseDTO> searchStundetsByNameAndCourse(String name, String course, Pageable pageable);
	
	List<StudentResponseDTO> searchStudentsByCourseUsingQuery(String course);
	
	List<StudentResponseDTO> searchStudentsByCourseUsingQueryLike(String course);
	
	Page<StudentResponseDTO> searchStudents(String name, String course,int page, int size,
			                            String sortBy, String direction);
	
	List<StudentResponseDTO> getAllStudentsWithCourses();
	
	List<StudentResponseDTO> getAllStudentsUsingEntityGraph();
	
	List<StudentProjection> getAllStudentsUsingProjection();
	
	List<StudentProjectionDTO> getAllStudentsUsingClassProjection();
	
	StudentResponseDTO patchStudent(Long id, StudentPatchRequestDTO dto);
	
	List<StudentResponseDTO> bulkInsertDetails(List<StudentRequestDTO> dto);
	
	void bulkDeleteStudents(List<Long> ids);
	
	Integer countActiveStudents();
	
	List<String> findAllActiveStudentNames();
	
}
