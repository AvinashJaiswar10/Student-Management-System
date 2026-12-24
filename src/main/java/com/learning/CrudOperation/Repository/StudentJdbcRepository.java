package com.learning.CrudOperation.Repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class StudentJdbcRepository {
 
   private final JdbcTemplate jdbcTemplate;
   
   
   public Integer countActiveStudents() {

	    String sql = "SELECT COUNT(*) FROM students WHERE deleted = false";

	    return jdbcTemplate.queryForObject(sql, Integer.class);
	}
   
   public List<String> findAllActiveStudentNames() {

	    String sql = "SELECT name FROM students WHERE deleted = false";

	    return jdbcTemplate.query(sql,(rs, rowNum) -> rs.getString("name"));
	    
   }
}
