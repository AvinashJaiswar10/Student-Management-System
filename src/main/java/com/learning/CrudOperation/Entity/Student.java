package com.learning.CrudOperation.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@Table(name = "students")
public class Student extends BaseEntity{
      
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	  
	  @Column(nullable = false)
	  @NotBlank(message = "Name must not be blank")
	  @Size(max = 30)
	  private String name;
	  
	  @Column(unique = true, nullable = false)
	  @Email(message = "Please provide a valid emai")
	  @NotBlank
	  private String email;
	  
	  @ManyToOne(fetch = FetchType.LAZY)
	  @JoinColumn(name = "course_id")
	  private Course course; 
	  
	  private boolean deleted = false;
	  
	  
}
