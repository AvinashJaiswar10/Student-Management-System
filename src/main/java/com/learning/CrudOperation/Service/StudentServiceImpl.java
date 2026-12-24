package com.learning.CrudOperation.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.learning.CrudOperation.DTO.StudentPatchRequestDTO;
import com.learning.CrudOperation.DTO.StudentProjectionDTO;
import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.DTO.StudentResponseDTO;
import com.learning.CrudOperation.Entity.Course;
import com.learning.CrudOperation.Entity.Student;
import com.learning.CrudOperation.Exception.CourseNotFoundException;
import com.learning.CrudOperation.Exception.EmailAlreadyExistsException;
import com.learning.CrudOperation.Exception.StudentNotFoundException;
import com.learning.CrudOperation.Mapper.StudentMapper;
import com.learning.CrudOperation.Projection.StudentProjection;
import com.learning.CrudOperation.Repository.CourseRepository;
import com.learning.CrudOperation.Repository.StudentJdbcRepository;
import com.learning.CrudOperation.Repository.StudentRepository;
import com.learning.CrudOperation.Repository.StudentSpecification;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


//Student service implementation and business logic
@Service
public class StudentServiceImpl implements StudentService{
	
	public final StudentRepository studentRepository;
	  public final StudentMapper mapper;
	  public final CourseRepository courseRepository;
	  
	  private final StudentJdbcRepository jdbcRepository;
	  
	  private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class); 
	  
	  public StudentServiceImpl(StudentRepository repository,StudentMapper mapper,
			                    CourseRepository courseRepository,StudentJdbcRepository jdbcRepository) {
		  this.studentRepository = repository;
		  this.mapper = mapper;
		  this.courseRepository = courseRepository;
		  this.jdbcRepository = jdbcRepository;
	  }
	    
	@Transactional
	@Override
	public StudentResponseDTO createStudent(StudentRequestDTO dto) {
		
		logger.info("Creating student with email: {}", dto.getEmail());
		 Student student = new Student();
		 student.setName(dto.getName());
		 student.setEmail(dto.getEmail());
		 Optional<Course> optional=  courseRepository.findById(dto.getCourseId());
		   if(optional.isEmpty()) {
			   logger.warn("Course not found with ID: {}", dto.getCourseId());
			   throw new CourseNotFoundException("Please Enter Correct Course Id");
		   }
		 student.setCourse(optional.get());
		 
		 Boolean emailCheck = studentRepository.existsByEmailIgnoreCase(dto.getEmail());
		 if(emailCheck) {
			 throw new EmailAlreadyExistsException("Email Already Exists");
		 }
		 
		 Student savedStudent =  studentRepository.save(student);
		 logger.info("Student created successfully with ID: {}", savedStudent.getId());
		
		return mapper.toResponseDTO(savedStudent);
	}
   
	@Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> getAllStudents() {
		
		List<Student> students = studentRepository.findByDeletedFalse();
		List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		
		for(Student student : students) {
	             
			responseList.add(mapper.toResponseDTO(student));
		}
		return responseList;
	}
    
	// Practicing Git feature branch
	
	@Transactional(readOnly = true)
	@Override
	public StudentResponseDTO getStudentById(Long id) {
		
		Student student = studentRepository.findByIdAndDeletedFalse(id).
				orElseThrow(() -> new StudentNotFoundException("Student Not Found"));

		return mapper.toResponseDTO(student);
	}
	@Transactional
	@Override
	public StudentResponseDTO updatedStudent(Long id, StudentRequestDTO studentDetails) {
		 Student existingStudent =studentRepository.findByIdAndDeletedFalse(id).
				           orElseThrow(()-> new StudentNotFoundException("Student Not Found"));
		 
		 boolean emailCheck = studentRepository.existsByEmailIgnoreCaseAndIdNot(studentDetails.getEmail(), id);
		 
		 if(emailCheck) {
			 throw new EmailAlreadyExistsException("Email Already Exists");
		 }
		 
		 
		 existingStudent.setName(studentDetails.getName());
		 existingStudent.setEmail(studentDetails.getEmail());
		 
		 Optional<Course> optional=  courseRepository.findById(studentDetails.getCourseId());
		   if(optional.isEmpty()) {
			   throw new CourseNotFoundException("Please Enter Correct Course Id");
		   }
		   existingStudent.setCourse(optional.get());
		 
		 //existingStudent.setCourse(studentDetails.getCourse());
		 
		 Student updateStudent = studentRepository.save(existingStudent);
		 
		return mapper.toResponseDTO(updateStudent);
	}
    @Transactional
	@Override
	public void deleteStudent(Long id) {
		Student existingStudent =studentRepository.findByIdAndDeletedFalse(id).
				 orElseThrow(()-> new StudentNotFoundException("Student Not Found"));
		existingStudent.setDeleted(true);
		studentRepository.save(existingStudent);
	}

    @Transactional(readOnly = true)
	@Override
	public Page<StudentResponseDTO> getAllStudents(Pageable pageable) {
	    
		Page<Student> students = studentRepository.findByDeletedFalse(pageable);
		
		Page<StudentResponseDTO> studentDto = students.map( student -> {

			return mapper.toResponseDTO(student);
	});
		return studentDto;
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> searchStudentsByName(String name) {
		
		 List<Student> students = studentRepository.findByNameContainingIgnoreCaseAndDeletedFalse(name);
		 
		 List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		 
		   for(Student student : students) {
			   
			   responseList.add(mapper.toResponseDTO(student));
		   }
		
		return responseList;
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> searchStudentsByCourse(String course) {
		 List<Student>  students = studentRepository.findByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(course);
		 
		 List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		 
		 for(Student student : students) {
			 
			 responseList.add(mapper.toResponseDTO(student));
		 }
	 	
		return responseList;
	}

    @Transactional(readOnly = true)
	@Override
	public StudentResponseDTO searchStudentByEmail(String email) {
		  
		Student student = studentRepository.findByEmailContainingIgnoreCaseAndDeletedFalse(email);
		
		  if(student != null) {
			  
		 return mapper.toResponseDTO(student);
		  }else {
			  throw new StudentNotFoundException("Student Not Found With This Email");
		  }
		   
		
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> searchStundetsByNameAndCourse(String name, String course) {
		
		List<Student> students = studentRepository.
				        findByNameContainingIgnoreCaseAndCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(name, course);
		
		List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		
		for(Student student : students) {
			 
			 responseList.add(mapper.toResponseDTO(student));
		}
		
		return responseList;
	}

    @Transactional(readOnly = true)
	@Override
	public Page<StudentResponseDTO> searchStudentsByCourse(String course, Pageable pageable) {
		
		Page<Student> students = studentRepository.findByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(course, pageable);
		
		Page<StudentResponseDTO> studentDto = students.map( student -> {

			return mapper.toResponseDTO(student);
	});
		return studentDto;

	}

    @Transactional(readOnly = true)
	@Override
	public Page<StudentResponseDTO> searchStundetsByNameAndCourse(String name, String course, Pageable pageable) {
		
		Page<Student> students = studentRepository.
				findByNameContainingIgnoreCaseAndCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(name, course, pageable);
				                                        
		
		Page<StudentResponseDTO> responsePage = students.map(student -> {
			
			return mapper.toResponseDTO(student);
		});
		
		return responsePage;
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> searchStudentsByCourseUsingQuery(String course) {
		 
		List<Student> students = studentRepository.findStudentsByCourse_CourseNameIgnoreCaseAndDeletedFalse(course);
		
		List<StudentResponseDTO> response = new ArrayList<StudentResponseDTO>();
		
		for(Student student : students) {
			
			response.add(mapper.toResponseDTO(student));
		}
		
		return response;
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> searchStudentsByCourseUsingQueryLike(String course) {
		
		List<Student> students = studentRepository.findStudentsByCourse_CourseNameContainingIgnoreCaseAndDeletedFalse(course);
		
		List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		
		for(Student student : students) {
			
			responseList.add(mapper.toResponseDTO(student));
		}
		return responseList;
	}
    
    @Transactional(readOnly = true)
	@Override
	public Page<StudentResponseDTO> searchStudents(String name, String course,int page , int size , String sortBy, String  direction){
			
		Sort sort = direction.equalsIgnoreCase("asc")
				?Sort.by(sortBy).ascending()
			    : Sort.by(sortBy).descending();
		
		Pageable pageable = PageRequest.of(page, size,sort);
		
	   Specification<Student> specification = new StudentSpecification(name, course);
	   
	   Page<Student>  students = studentRepository.findAll(specification,pageable);
	   
	   Page<StudentResponseDTO> studentDto = students.map(student ->{
		  
		   return mapper.toResponseDTO(student);
		   
		  // return students.map(mapper::toResponseDTO);// sorted way to write the return value of StudentResponceDto
	   });
	   
	   return studentDto;
	   
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> getAllStudentsWithCourses() {
		
		List<Student> students = studentRepository.findAllStudentsWithCoursesAndDeletedFalse();
		
		List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		
		for(Student student : students) {
			
			responseList.add(mapper.toResponseDTO(student));
			
		}
		return responseList;
	}
    @Transactional(readOnly = true)
	@Override
	public List<StudentResponseDTO> getAllStudentsUsingEntityGraph() {
	
		List<Student> students = studentRepository.findAllStudentsUsingEntityGraphAndDeletedFalse();
		
		List<StudentResponseDTO> responseList = new ArrayList<StudentResponseDTO>();
		
		for(Student student : students) {
			
			responseList.add(mapper.toResponseDTO(student));
		}
		
		return responseList;
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentProjection> getAllStudentsUsingProjection() {
		
		return studentRepository.findAllProjectedByAndDeletedFalse();
	}

    @Transactional(readOnly = true)
	@Override
	public List<StudentProjectionDTO> getAllStudentsUsingClassProjection() {
		
		return studentRepository.findAllStudentsUsingClassProjectionAndDeletedFalse();
	}

    @Transactional
	@Override
	public StudentResponseDTO patchStudent(Long id, StudentPatchRequestDTO dto) {
		
		Student student = studentRepository.findById(id).
				          orElseThrow(() -> new StudentNotFoundException("Student Not Found"));
		
		if(dto.getName()!=null) {
			if(dto.getName().isBlank()) {
				throw new IllegalArgumentException("Name must not be blank");
		}
			student.setName(dto.getName());
		}
		
		if(dto.getEmail() !=null) {
			if(dto.getEmail().isBlank()) {
				throw new IllegalArgumentException("Email must not be blank");
			}
			boolean emailCheck = studentRepository.existsByEmailIgnoreCaseAndIdNot(dto.getEmail(), id);
			 
			 if(emailCheck) {
				 throw new EmailAlreadyExistsException("Email Already Exists");
			 }
			 student.setEmail(dto.getEmail());
		}
		
		if(dto.getCourseId() !=null) {
			Course course = courseRepository.findById(dto.getCourseId()).
					        orElseThrow(()-> new CourseNotFoundException("Given Course id must be correct"));
			
			student.setCourse(course);
		}
		
		if(dto.getName()== null && dto.getEmail() == null && dto.getCourseId() ==null) {
			throw new IllegalArgumentException("At least one field must be provided for update");
		}
		
		Student updateStudent = studentRepository.save(student);
		 
		return mapper.toResponseDTO(updateStudent);
	}
    
    @Transactional
	@Override
	public List<StudentResponseDTO> bulkInsertDetails(List<StudentRequestDTO> dto) {
    	
    	if (dto == null || dto.isEmpty()) {
    	    throw new IllegalArgumentException("Student list must not be empty");
    	}
		
		List<Student> students = new ArrayList<Student>();
		
		Set<String> batchEmails = new HashSet<>();
		
		for(StudentRequestDTO studdentDTO : dto) {
			
			if (!batchEmails.add(studdentDTO.getEmail().toLowerCase(Locale.ROOT))) {
			    throw new EmailAlreadyExistsException("Duplicate email in request");
			}
			
			if (studentRepository.existsByEmailIgnoreCase(studdentDTO.getEmail())) {
			    throw new EmailAlreadyExistsException("Email Already Exists:" + studdentDTO.getEmail());
			}
			
			Student student =  mapper.toEntity(studdentDTO);
			
			Course course =  courseRepository.findById(studdentDTO.getCourseId()).
			                          orElseThrow(() -> new CourseNotFoundException("Course Not Found"));
			
			student.setCourse(course);
			
			students.add(student);
		}
		List<Student> savedStudents = studentRepository.saveAll(students);
		
		return savedStudents.stream()
				.map(mapper :: toResponseDTO)
				.collect(Collectors.toList());
	}

    @Transactional
	@Override
	public void bulkDeleteStudents(List<Long> ids) {
	
		
		if(ids== null || ids.isEmpty()) {
			 throw new IllegalArgumentException("Student ID list must not be empty");
		}
		
		Set<Long> uniqueIds = new HashSet<>(ids);
		
		if (uniqueIds.size() != ids.size()) {
		    throw new IllegalArgumentException("Duplicate Student IDs are not allowed");
		}
		
		List<Student> students = studentRepository.findAllByIdInAndDeletedFalse(ids);
		
		if (students.size() != ids.size()) {
		    throw new StudentNotFoundException("One or more Student IDs were not found");
		}
		for(Student student : students) {
			
			student.setDeleted(true);
			
		}
		studentRepository.saveAll(students);
	}

    @PostConstruct
    public void init() {
        System.out.println("StudentServiceImpl Bean Initialized");
    }
    
    @PreDestroy
    public void destroy() {
        System.out.println("StudentServiceImpl Bean Destroyed");
        logger.info("StudentServiceImpl Bean Destroyed");
    }
    @Override
    public Integer countActiveStudents() {
        return jdbcRepository.countActiveStudents();
    }
    
    @Override
    public List<String> findAllActiveStudentNames() {
        return jdbcRepository.findAllActiveStudentNames();
    }
}
