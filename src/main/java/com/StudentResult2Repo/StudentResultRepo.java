package com.StudentResult2Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.StudentResult2Entity.Results;

public interface StudentResultRepo  extends JpaRepository<Results,Integer>{
	
//	@Query("select  Results r WHERE r.totalMarks BETWEEN :a AND :b")
	//List<Results> findByTotalMarksBetween(@Param("a") int a, @Param("b") int b);


}
