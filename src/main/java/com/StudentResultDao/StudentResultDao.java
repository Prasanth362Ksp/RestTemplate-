package com.StudentResultDao;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.StudentResult2Entity.Results;
import com.StudentResult2Repo.StudentResultRepo;

@Repository
public class StudentResultDao {
	
	@Autowired 
	private StudentResultRepo   repo;

	// post all 
	public List<Results> daoStrpojo(List<Results> ls) {
		// TODO Auto-generated method stub
		return repo.saveAll(ls);
	}

	// getall 
	public List<Results> srGetServices() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	// toper
	public List<Results> toper() {
		return repo.findAll();
	}

	
	public Collection<Results> thirdMax() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}


	public List<Results> rangeBet(int a, int b) {
		// TODO Auto-generated method stub
		return repo.findAll();
	}


	public String deltes(int id) {
		
		 repo.deleteById(id);
		
		return "dleted-Success";
	}

	public Results Updates(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow(null);
	}

	


}
