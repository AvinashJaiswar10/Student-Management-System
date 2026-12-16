package com.learning.CrudOperation.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.CrudOperation.DTO.ApiResponseDTO;
import com.learning.CrudOperation.DTO.CourseRequestDTO;
import com.learning.CrudOperation.DTO.CourseResponseDTO;
import com.learning.CrudOperation.Service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(
	    name = "Course Management",
	    description = "APIs for managing courses"
	)
@RestController
@RequestMapping("/api/courses")
public class CourseController {
	
	public final  CourseService service;
	
	public CourseController(CourseService service) {
		this.service = service;
	}
	@ApiResponse(responseCode = "201", description = "Course created successfully")
	@ApiResponse(responseCode = "400", description = "Invalid course request")
	@ApiResponse(responseCode = "409", description = "Course already exists")
	
	 @PostMapping
	  public ResponseEntity<ApiResponseDTO<CourseResponseDTO>> createCourse(@RequestBody @Valid CourseRequestDTO dto){
		  
		  CourseResponseDTO responseDto = service.createCourse(dto);
		  
		  ApiResponseDTO<CourseResponseDTO> response = new ApiResponseDTO<CourseResponseDTO>
		  (true,
		   "Course Created Successfully", responseDto);
		  
		  return new ResponseEntity<ApiResponseDTO<CourseResponseDTO>>(response,HttpStatus.CREATED); 
	  }
	
	 @Operation(
	 			summary = "Get all courses",
	 			description = "Retrieve all courses from the database"
	 			)
	  @GetMapping
      public ResponseEntity<ApiResponseDTO<List<CourseResponseDTO>>> getAllCourses(){
    	  
    	  List<CourseResponseDTO> dtoList = service.getAllCourses();
    	  
    	  ApiResponseDTO<List<CourseResponseDTO>> response = new ApiResponseDTO<List<CourseResponseDTO>>
		  (true,
		   "Courses fetched Successfully", dtoList);
    	  
    	  return new ResponseEntity<ApiResponseDTO<List<CourseResponseDTO>>>(response,HttpStatus.OK);
      }
      
	  @GetMapping("/{id}")
      public ResponseEntity<ApiResponseDTO<CourseResponseDTO>> getCourseById(@PathVariable Long id){
    	  
    	  CourseResponseDTO dto = service.getCourseById(id);
    	  
    	  ApiResponseDTO<CourseResponseDTO> response = new ApiResponseDTO<CourseResponseDTO>
		  (true,
		   "Course fetched Successfully", dto);
    	  
    	  return new ResponseEntity<ApiResponseDTO<CourseResponseDTO>>(response,HttpStatus.OK);
      }
	  
	  @PutMapping("/{id}")
	  public ResponseEntity<ApiResponseDTO<CourseResponseDTO>> updateCourse(@PathVariable Long id,
			                                                                @RequestBody CourseRequestDTO dto){
		  CourseResponseDTO responseDto = service.updateCourse(id, dto);
		  
		  ApiResponseDTO<CourseResponseDTO> response = new ApiResponseDTO<CourseResponseDTO>
		  (true,
		   "Course Updated Successfully", responseDto);
    	  
    	  return new ResponseEntity<ApiResponseDTO<CourseResponseDTO>>(response,HttpStatus.OK);
	  }
	  
	  @DeleteMapping("/{id}")
	  public ResponseEntity<ApiResponseDTO<Void>> deleteCourse( @PathVariable Long id){
		  
		  service.deleteCourse(id);
		  
		  ApiResponseDTO<Void> response = new ApiResponseDTO<Void>
		  (true,
		   "Course Deleted Successfully", null);
		  
		  return new ResponseEntity<ApiResponseDTO<Void>>(response,HttpStatus.OK);
	  }
}









