package com.StudentResultRestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.StudentResult2Entity.Results;
import com.StudetResultService.StudentResult;



@RestController
@RequestMapping("/api/result")
public class StudentRestController {
	
	
	@Autowired 
	private StudentResult services;

	// post
	
	@PostMapping("/add")
	public List<Results> srPost()  {
		
		return services.srPostService();
		
	}
	
	// get All Details
	
	@GetMapping("/get")
	public List<Results>  srGet() {
		
		return services.srGetService();
	}
	
	
	@PutMapping("/update/{id}")
	public String srUpdate(@RequestBody Results rs ,@PathVariable int id) {
		
		return services.srUpdateService(rs,id);
		
	}
	
	@DeleteMapping("/delete")
	public String srDelete(@RequestParam int id) {
		
		return services.srDelte(id);
	}
	
	
	
	 @GetMapping("/topper")
	    public Results getTopper() {
	        return services.getTopper();
	    }

	
	@GetMapping("/get3Topper")
	public List<Results> getStu3Details() {
		
		
		return  services.getStu3Details();
			
	}
	@GetMapping("/range/{a}/{b}")
	public List<Results> rangeBet(@PathVariable int a,@PathVariable int b) {
		return services.rangeBetService(a,b);
	}

}
