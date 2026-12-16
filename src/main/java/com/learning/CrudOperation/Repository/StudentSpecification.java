package com.learning.CrudOperation.Repository;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import com.learning.CrudOperation.Entity.Student;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class StudentSpecification implements Specification<Student>{
	
	private String name;
	
	private String course;
	
	 public StudentSpecification(String name, String course) {
		 this.name = name;
		 this.course = course;
	 }

	@Override
	public @Nullable Predicate toPredicate(Root<Student> root, CriteriaQuery<?> query,
			CriteriaBuilder criteriaBuilder) {
		
		 Predicate predicate = criteriaBuilder.isFalse(root.get("deleted"));
		
		List<Predicate> predicates = new ArrayList<Predicate>();
		
		if(name!=null && !name.isBlank()) {
			predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
		}
		
		if(course!=null && !course.isBlank()) {
			predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.join("course").get("courseName")), "%" + course.toLowerCase() + "%"));
		}
		  
		predicates.add(predicate);
		return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
	}

}
