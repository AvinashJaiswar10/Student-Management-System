package com.learning.CrudOperation.Entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
@Table(name = "courses")
public class Course extends BaseEntity{
      
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	
	  @Column(unique = true, nullable = false)
	  @NotBlank(message = "Course name must not be blank")
	  @Size(max = 20)
	  private String courseName;
	  
	  @OneToMany(mappedBy = "course")
	  private  List<Student> students; 
	    
}
