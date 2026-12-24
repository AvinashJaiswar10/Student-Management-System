package com.learning.CrudOperation.Repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import com.learning.CrudOperation.DTO.StudentProjectionDTO;
import com.learning.CrudOperation.Entity.Course;
import com.learning.CrudOperation.Entity.Student;
import com.learning.CrudOperation.Projection.StudentProjection;

@DataJpaTest
public class StudentRepositoryTest {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private CourseRepository courseRepository;
	
	@Test
	void saveStudent_Success(){
		
		Student student = new Student();
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");
		
		studentRepository.save(student);
		
		assertNotNull(student.getId());
		
		assertEquals("Avinash",student.getName());
		assertEquals("avinash@gmail.com",student.getEmail());
	}
	@Test
	void findStudentById_Success() {
		Student student = new Student();
		student.setName("Avinash");
		student.setEmail("avinash@gmail.com");
		
		studentRepository.save(student);
		
		Optional<Student> optional = studentRepository.findById(student.getId());
		
		assertTrue(optional.isPresent());
		assertEquals("Avinash",optional.get().getName());
	}
	@Test
	void findStudentById_NotFound() {
	    Optional<Student> optional = studentRepository.findById(999L);

	    assertTrue(optional.isEmpty());
	}
	
	@Test
	void findAllStudents_Success() {
	    Student student1 = new Student();
	    student1.setName("Avinash");
	    student1.setEmail("avinash@gmail.com");

	    Student student2 = new Student();
	    student2.setName("Rahul");
	    student2.setEmail("rahul@gmail.com");

	    studentRepository.save(student1);
	    studentRepository.save(student2);

	    List<Student> students = studentRepository.findAll();

	    assertEquals(2, students.size());
	}
	
	@Test
	void updateStudent_Success() {
	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");

	    Student savedStudent = studentRepository.save(student);

	    savedStudent.setName("Avinash Updated");
	    studentRepository.save(savedStudent);

	    Optional<Student> optional =
	            studentRepository.findById(savedStudent.getId());

	    assertTrue(optional.isPresent());
	    assertEquals("Avinash Updated", optional.get().getName());
	}
	
	@Test
	void deleteStudent_Success() {
	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");

	    Student savedStudent = studentRepository.save(student);

	    studentRepository.deleteById(savedStudent.getId());

	    Optional<Student> optional =
	            studentRepository.findById(savedStudent.getId());

	    assertTrue(optional.isEmpty());
	}
	@Test
	void existsByEmailIgnoreCase_Success() {
	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");

	    studentRepository.save(student);

	    boolean exists =
	            studentRepository.existsByEmailIgnoreCase("AVINASH@GMAIL.COM");

	    assertTrue(exists);
	}
	
	////Strat with Soft delete Test
	
	
	@Test
	void findByDeletedFalse_Success() {

	    Student student1 = new Student();
	    student1.setName("Avinash");
	    student1.setEmail("avinash@gmail.com");

	    Student student2 = new Student();
	    student2.setName("Rahul");
	    student2.setEmail("rahul@gmail.com");
	    student2.setDeleted(true);

	    studentRepository.save(student1);
	    studentRepository.save(student2);

	    List<Student> students = studentRepository.findByDeletedFalse();

	    assertEquals(1, students.size());
	    assertEquals("Avinash", students.get(0).getName());
	}
	
	@Test
	void findByIdAndDeletedFalse_Success() {

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");

	    Student savedStudent = studentRepository.save(student);

	    Optional<Student> result =
	            studentRepository.findByIdAndDeletedFalse(savedStudent.getId());

	    assertTrue(result.isPresent());
	    assertEquals("Avinash", result.get().getName());
	}
	
	@Test
	void findByIdAndDeletedFalse_SoftDeletedStudent() {

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setDeleted(true);

	    Student savedStudent = studentRepository.save(student);

	    Optional<Student> result =
	            studentRepository.findByIdAndDeletedFalse(savedStudent.getId());

	    assertTrue(result.isEmpty());
	}
	
	////filtering methods.
	
	
	@Test
	void findByNameContainingIgnoreCaseAndDeletedFalse_Success() {

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findByNameContainingIgnoreCaseAndDeletedFalse("avi");

	    assertEquals(1, result.size());
	    assertEquals("Avinash", result.get(0).getName());
	}
	
	@Test
	void findByCourseNameContainingIgnoreCaseAndDeletedFalse_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse("jav");

	    assertEquals(1, result.size());
	    assertEquals("Avinash", result.get(0).getName());
	}
	
	@Test
	void findByEmailContainingIgnoreCaseAndDeletedFalse_Success() {

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    studentRepository.save(student);

	    Student result =
	            studentRepository.findByEmailContainingIgnoreCaseAndDeletedFalse("AVINASH");

	    assertNotNull(result);
	    assertEquals("avinash@gmail.com", result.getEmail());
	}
	
	@Test
	void findByNameAndCourseContainingIgnoreCaseAndDeletedFalse_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findByNameContainingIgnoreCaseAndCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(
	                    "avi", "jav");

	    assertEquals(1, result.size());
	}
	
	
	////pagination testing.
	
	@Test
	void findByDeletedFalse_Pagination() {

	    Student student1 = new Student();
	    student1.setName("Avinash");
	    student1.setEmail("avinash@gmail.com");

	    Student student2 = new Student();
	    student2.setName("Rahul");
	    student2.setEmail("rahul@gmail.com");

	    Student student3 = new Student();
	    student3.setName("Amit");
	    student3.setEmail("amit@gmail.com");

	    studentRepository.saveAll(List.of(student1, student2, student3));

	    Pageable pageable = PageRequest.of(0, 2);

	    Page<Student> result = studentRepository.findByDeletedFalse(pageable);

	    assertEquals(2, result.getContent().size());
	    assertEquals(3, result.getTotalElements());
	    assertEquals(2, result.getTotalPages());
	}
	
	@Test
	void findByCourseName_Pagination() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student1 = new Student();
	    student1.setName("Avinash");
	    student1.setEmail("avinash@gmail.com");
	    student1.setCourse(savedCourse);

	    Student student2 = new Student();
	    student2.setName("Rahul");
	    student2.setEmail("rahul@gmail.com");
	    student2.setCourse(savedCourse);

	    studentRepository.saveAll(List.of(student1, student2));

	    Pageable pageable = PageRequest.of(0, 1);

	    Page<Student> result =
	            studentRepository.findByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(
	                    "java", pageable);

	    assertEquals(1, result.getContent().size());
	    assertEquals(2, result.getTotalElements());
	}
	
	
	////custom JPQL queries.
	
	
	@Test
	void findStudentsByCourseNameIgnoreCase_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findStudentsByCourse_CourseNameIgnoreCaseAndDeletedFalse("JAVA");

	    assertEquals(1, result.size());
	    assertEquals("Avinash", result.get(0).getName());
	}
	
	@Test
	void findStudentsByCourseNameContainingIgnoreCase_Success() {

	    Course course = new Course();
	    course.setCourseName("Java Spring Boot");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findStudentsByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse("spring");

	    assertEquals(1, result.size());
	    assertEquals("Avinash", result.get(0).getName());
	}
	
	/////JOIN FETCH and EntityGraph.
	
	@Test
	void findAllStudentsWithCourses_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findAllStudentsWithCoursesAndDeletedFalse();

	    assertEquals(1, result.size());
	    assertNotNull(result.get(0).getCourse());
	    assertEquals("Java", result.get(0).getCourse().getCourseName());
	}
	
	@Test
	void findAllStudentsUsingEntityGraph_Success() {

	    Course course = new Course();
	    course.setCourseName("Spring Boot");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Rahul");
	    student.setEmail("rahul@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<Student> result =
	            studentRepository.findAllStudentsUsingEntityGraphAndDeletedFalse();

	    assertEquals(1, result.size());
	    assertNotNull(result.get(0).getCourse());
	    assertEquals("Spring Boot", result.get(0).getCourse().getCourseName());
	}
	
	/////Projection queries.
	
	// Interface-based projection
	
	@Test
	void findAllProjectedByAndDeletedFalse_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<StudentProjection> result =
	            studentRepository.findAllProjectedByAndDeletedFalse();

	    assertEquals(1, result.size());
	    assertEquals("Avinash", result.get(0).getName());
	    assertEquals("avinash@gmail.com", result.get(0).getEmail());
	    assertEquals("Java", result.get(0).getCourse().getCourseName());
	}
	
	////Class-based projection
	
	@Test
	void findAllStudentsUsingClassProjectionAndDeletedFalse_Success() {

	    Course course = new Course();
	    course.setCourseName("Spring Boot");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Rahul");
	    student.setEmail("rahul@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    List<StudentProjectionDTO> result =
	            studentRepository.findAllStudentsUsingClassProjectionAndDeletedFalse();

	    assertEquals(1, result.size());
	    assertEquals("Rahul", result.get(0).getName());
	    assertEquals("rahul@gmail.com", result.get(0).getEmail());
	    assertEquals("Spring Boot", result.get(0).getCourseName());
	}
	
	
	////existence checks and bulk lookup methods.
	
	
	@Test
	void existsByCourseId_Success() {

	    Course course = new Course();
	    course.setCourseName("Java");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Avinash");
	    student.setEmail("avinash@gmail.com");
	    student.setCourse(savedCourse);
	    studentRepository.save(student);

	    boolean exists = studentRepository.existsByCourse_Id(savedCourse.getId());

	    assertTrue(exists);
	}
	
	@Test
	void existsByCourseIdAndDeletedFalse_Success() {

	    Course course = new Course();
	    course.setCourseName("Spring Boot");
	    Course savedCourse = courseRepository.save(course);

	    Student student = new Student();
	    student.setName("Rahul");
	    student.setEmail("rahul@gmail.com");
	    student.setCourse(savedCourse);
	    student.setDeleted(true);
	    studentRepository.save(student);

	    boolean exists = studentRepository.existsByCourse_IdAndDeletedFalse(savedCourse.getId());

	    assertFalse(exists);
	}
	
	@Test
	void existsByEmailIgnoreCase_NotFound() {

	    boolean exists = studentRepository.existsByEmailIgnoreCase("unknown@gmail.com");

	    assertFalse(exists);
	}
	
	@Test
	void findAllByIdInAndDeletedFalse_Success() {

	    Student student1 = new Student();
	    student1.setName("Avinash");
	    student1.setEmail("avinash@gmail.com");

	    Student student2 = new Student();
	    student2.setName("Rahul");
	    student2.setEmail("rahul@gmail.com");
	    student2.setDeleted(true);

	    Student saved1 = studentRepository.save(student1);
	    Student saved2 = studentRepository.save(student2);

	    List<Student> result = studentRepository.findAllByIdInAndDeletedFalse(
	            List.of(saved1.getId(), saved2.getId()));

	    assertEquals(1, result.size());
	    assertEquals("Avinash", result.get(0).getName());
	}
	
	
}
