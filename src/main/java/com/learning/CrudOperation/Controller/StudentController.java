package com.learning.CrudOperation.Controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.learning.CrudOperation.DTO.ApiResponseDTO;
import com.learning.CrudOperation.DTO.StudentPatchRequestDTO;
import com.learning.CrudOperation.DTO.StudentProjectionDTO;
import com.learning.CrudOperation.DTO.StudentRequestDTO;
import com.learning.CrudOperation.DTO.StudentResponseDTO;
import com.learning.CrudOperation.Projection.StudentProjection;
import com.learning.CrudOperation.Service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(
	 name = "Student Management",
	 description = "APIs for managing student records"
	)

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service = service;
	}
	
	@ApiResponse(responseCode = "201", description = "Student created successfully")
	@ApiResponse(responseCode = "400", description = "Invalid student request data")
	@ApiResponse(responseCode = "409", description = "Student email already exists")
	
	@PostMapping
	public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> createStudent
	                          (@RequestBody @Valid StudentRequestDTO dto) {
		
		StudentResponseDTO student = service.createStudent(dto);
		
		ApiResponseDTO<StudentResponseDTO> response =
				 new ApiResponseDTO<StudentResponseDTO>
		         (true,
		          "Student created successfully"
		        		 , student);
        return new ResponseEntity<ApiResponseDTO<StudentResponseDTO>>(response, HttpStatus.CREATED);
    }
	 @ApiResponse(responseCode = "200", description = "Student retrieved successfully")
	 @ApiResponse(responseCode = "404", description = "Student not found")
     @GetMapping("/{id}")
	 public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> getStudentById(@PathVariable Long id){
    	 
    	 StudentResponseDTO student = service.getStudentById(id);
    	 
    	 ApiResponseDTO<StudentResponseDTO> response = new ApiResponseDTO<StudentResponseDTO>
    	       (true,
    	        "Student fetched successfully",
    	         student);
		 
		 return new ResponseEntity<>(response, HttpStatus.OK);
	 }
     
     @Operation(
 			summary = "Get all students",
 			description = "Retrieve all active students from the database"
 			)
	  @GetMapping
	   public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> getAllStudents (){
		  
		   List<StudentResponseDTO> student = service.getAllStudents();
		   
		   ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		          (true,
		           "All Student fetched successfully",
		           student);
		  
		   return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>>(response,HttpStatus.OK);
	   }
	   
	  @PutMapping("/{id}")
	   public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> updatedStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO student){
		  
		  StudentResponseDTO stuUpdate = service.updatedStudent(id, student);
		  
		  ApiResponseDTO<StudentResponseDTO> response = new ApiResponseDTO<StudentResponseDTO>
		    (true,
		     "Student Details Updated Successfully",
		     stuUpdate);
		  
		   return new ResponseEntity<ApiResponseDTO<StudentResponseDTO>>(response,HttpStatus.OK);
	   }
	  
	  @PatchMapping("/{id}")
	  public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> patchStudent(@PathVariable Long id,
			                                                    @Valid @RequestBody StudentPatchRequestDTO dto){
		  
          StudentResponseDTO stuUpdate =  service.patchStudent(id, dto);
		  
		  ApiResponseDTO<StudentResponseDTO> response = new ApiResponseDTO<StudentResponseDTO>
		    (true,
		     "Student Details Updated Successfully",
		     stuUpdate);
		  
		   return new ResponseEntity<ApiResponseDTO<StudentResponseDTO>>(response,HttpStatus.OK);
	  }
	  
	  
	   
	  @DeleteMapping("/{id}")
	   public ResponseEntity<ApiResponseDTO<Void>> deleteStudent( @PathVariable Long id){
	 
	         service.deleteStudent(id);
	   
	    ApiResponseDTO<Void> response = new ApiResponseDTO<Void>(true, "Student Deleted Successfully", null);
		   
		   return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.OK);
	   }
	  
	  @GetMapping("/pagination")
	  public ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>> getAllStudents(Pageable pageable){
		  
		  Page<StudentResponseDTO> students = service.getAllStudents(pageable);
		  
		  ApiResponseDTO<Page<StudentResponseDTO>> response = new ApiResponseDTO<Page<StudentResponseDTO>>
		  (true,
		     "All Students fetched successfully with Pagination",
		     students);
		  
		  return new ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>>(response,HttpStatus.OK);
	  }
	  @GetMapping("/name")
	  public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> getStudentsByName(@RequestParam String name){
		  
		  List<StudentResponseDTO> student = service.searchStudentsByName(name);
		  
		  ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Name",
			student);
		  
		  return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>>(response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/course")
	  public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> getStudnetsByCourse(@RequestParam String course){
		  
		  List<StudentResponseDTO> student = service.searchStudentsByCourse(course);
		  
		  ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Course",
			student);
		  
		  return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> (response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/email")
	  public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> getStudnetByEmail(@RequestParam String email){
		  
		  StudentResponseDTO student = service.searchStudentByEmail(email);
		  
		  ApiResponseDTO<StudentResponseDTO> response = new ApiResponseDTO<StudentResponseDTO>
		  (true,
		    "Student fetched successfully By Email",
		    student);
		  
		  return new ResponseEntity<ApiResponseDTO<StudentResponseDTO>>(response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/name/course")
	  public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> getStudnetsByNameAndCourse(@RequestParam String name,
			                                                               @RequestParam String course){
		  
		  List<StudentResponseDTO> students = service.searchStundetsByNameAndCourse(name, course);
		  
		  ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Name And Course",
			students);
		  
		  return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>>(response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/pagination/course")
	  public ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>> getStudentsByCourse(@RequestParam String course,
			                                                               Pageable pageable){
		  
		  Page<StudentResponseDTO> student = service.searchStudentsByCourse(course, pageable);
		  
		  ApiResponseDTO<Page<StudentResponseDTO>> response = new ApiResponseDTO<Page<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Course with Pagination",
			student);
		  
		  return new ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>> (response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/pagination/name/course")
	  public ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>> getStudentsByNameAndCourse(@RequestParam String name,@RequestParam String course,
			                                                               Pageable pageable){
		  
		  Page<StudentResponseDTO> student = service.searchStundetsByNameAndCourse(name, course, pageable);
		  
		  ApiResponseDTO<Page<StudentResponseDTO>> response = new ApiResponseDTO<Page<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Name And Course with Pagination",
			student);
		  
		  return new ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>>(response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/query/course")
	  public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> getStudnetsByCourseUsingQuery(@RequestParam String course){
		  
		  List<StudentResponseDTO> student = service.searchStudentsByCourseUsingQuery(course);
		  
		  ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Course",
			student);
		  
		  return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> (response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/query/like/course")
	  public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> getStudenttsByCourseUsingQueryLike(@RequestParam String course){
		  
		  List<StudentResponseDTO> student = service.searchStudentsByCourseUsingQueryLike(course);
		  
		  ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		  (true,
			"Student fetched successfully By Course",
			student);
		  
		  return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> (response,HttpStatus.OK);
	  }
	  
	  @GetMapping("/specification")
	  public ResponseEntity<Page<StudentResponseDTO>> searchStudents(@RequestParam(required = false) String name,
			                                             @RequestParam(required = false) String course,
			                                             int page , int size , String sortBy, String  direction) {
	      Page<StudentResponseDTO> students = service.searchStudents(name, course,page,size,sortBy,direction);
	      return new ResponseEntity<>(students, HttpStatus.OK);
	  }
	  
	  @GetMapping("/with-courses")
	   public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> searchAllStudentsWithCourses (){
		  
		   List<StudentResponseDTO> student = service.getAllStudentsWithCourses();
		   
		   ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		          (true,
		           "All Student fetched with Courses successfully Using Join Fetch",
		           student);
		  
		   return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>>(response,HttpStatus.OK);
	   }
	  
	  @GetMapping("/entity-graph")
	   public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> searchAllStudentsUsingEntityGraph (){
		  
		   List<StudentResponseDTO> student = service.getAllStudentsUsingEntityGraph();
		   
		   ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		          (true,
		           "All Student fetched with Courses successfully Using Entity Graph",
		           student);
		  
		   return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>>(response,HttpStatus.OK);
	   }
	  
	  @GetMapping("/projection")
	   public ResponseEntity<ApiResponseDTO<List<StudentProjection>>> getAllStudentsUsingProjection(){
		  
		   List<StudentProjection> student = service.getAllStudentsUsingProjection();
		   
		   ApiResponseDTO<List<StudentProjection>> response = new ApiResponseDTO<List<StudentProjection>>
		          (true,
		           "All Student fetched with Courses successfully Using Projection",
		           student);
		  
		   return new ResponseEntity<ApiResponseDTO<List<StudentProjection>>>(response,HttpStatus.OK);
	   }
	  
	  @GetMapping("/class-projection")
	   public ResponseEntity<ApiResponseDTO<List<StudentProjectionDTO>>> getAllStudentsUsingClassProjection(){
		  
		   List<StudentProjectionDTO> student = service.getAllStudentsUsingClassProjection();
		   
		   ApiResponseDTO<List<StudentProjectionDTO>> response = new ApiResponseDTO<List<StudentProjectionDTO>>
		          (true,
		           "All Student fetched with Courses successfully Using Class Projection",
		           student);
		  
		   return new ResponseEntity<ApiResponseDTO<List<StudentProjectionDTO>>>(response,HttpStatus.OK);
	   }
	  
	  @PostMapping("/bulk")
	   public ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>> bulkInsertStudents(@RequestBody @Valid List<@Valid StudentRequestDTO> dto){
		  
		   List<StudentResponseDTO> savedStudents = service.bulkInsertDetails(dto);
		   
		   ApiResponseDTO<List<StudentResponseDTO>> response = new ApiResponseDTO<List<StudentResponseDTO>>
		          (true,
		           "Students Created Successfully",
		           savedStudents);
		  
		   return new ResponseEntity<ApiResponseDTO<List<StudentResponseDTO>>>(response,HttpStatus.CREATED);
	   }
	  
	  @DeleteMapping("/bulk")
	   public ResponseEntity<ApiResponseDTO<Void>> bulkDeleteStudents(@RequestBody List<Long> ids){
		      
		  service.bulkDeleteStudents(ids);
		   
		   ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		          (true,
		           "Students Deleted Successfully",
		           null);
		  
		   return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.OK);
	   }
	  
	  @GetMapping("/count")
	  public ResponseEntity<ApiResponseDTO<Integer>> countActiveStudents() {

	      Integer count = service.countActiveStudents();

	      return ResponseEntity.ok(
	          new ApiResponseDTO<>(true, "Active student count fetched successfully", count)
	      );
	  }
	  
	  @GetMapping("/names")
	  public ResponseEntity<ApiResponseDTO<List<String>>> findAllActiveStudentNames() {

	      List<String> names = service.findAllActiveStudentNames();

	      return ResponseEntity.ok(
	          new ApiResponseDTO<>(true, "Active student names fetched successfully", names)
	      );
	  }
	  
}

