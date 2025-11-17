package com.StudetResultService;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.StudentResult2Entity.Results;
import com.StudentResultDao.StudentResultDao;
import com.StudnetDetailsDto.StudentdetailDto;

import StudentMarksheetDto.StudentMarksheetDtos;




@Service
public class  StudentResult {
	
	@Autowired
private	StudentResultDao dao;
	
	@Autowired
	private RestTemplate rt;
	public List<Results> srPostService() {

	    String url1 = "http://localhost:8090/api/marksheet/get";
	    String url2 = "http://localhost:8095/studentDetails/get";

	    List<StudentMarksheetDtos> marksList = rt.exchange(
	            url1,
	            HttpMethod.GET,
	            null,
	            new ParameterizedTypeReference<List<StudentMarksheetDtos>>() {}
	    ).getBody();

	    List<StudentdetailDto> stuDetails = rt.exchange(
	            url2,
	            HttpMethod.GET,
	            null,
	            new ParameterizedTypeReference<List<StudentdetailDto>>() {}
	    ).getBody();

	    List<Results> value = marksList.stream()
	    	    .map(x -> {

	    	        Results up = new Results();

	    	        // Set basic roll number
	    	        up.setRollNumber(x.getRollNumber());

	    	        // ⬇️ Find matching student details by roll number
	    	        StudentdetailDto stu = stuDetails.stream()
	    	                .filter(s -> s.getRollNumber().equals(x.getRollNumber()))
	    	                .findFirst()
	    	                .orElse(null);

	    	        if (stu != null) {
	    	            up.setName(stu.getName());
	    	        }

	    	        int total = x.getSem1Total() + x.getSem2Total();

	    	        if (x.getAttendance() >= 90) total += 5;

	    	        up.setTotalMarks(total);
	    	        double percentage = (total * 100.0) / 200;
	    	        
	    	        up.setPercentage(percentage);

	    	        return up;
	    	    })
	    	    .collect(Collectors.toList());


	    return dao.daoStrpojo(value);
	}

	    
	

	

	public String srUpdateService(Results rs ,int id) {
		
		
		Results  rm = dao.Updates(id);
		
		rm.setName(rs.getName());
   rm.setRollNumber(rs.getRollNumber());
   
 
   return "Updatedted";
		
	}

	public String srDelte(int id) {
		return dao.deltes(id);
	}

	// 1Toppers
	
	public Results getTopper() {
		// TODO Auto-generated method stub
		return dao.toper().stream().max(Comparator.comparingDouble(Results::getTotalMarks)).orElse(null);
	}

 // 3-Toppers
	public List<Results>  getStu3Details() {
		// TODO Auto-generated method stub
		return dao.thirdMax().stream().sorted(Comparator.comparingInt(Results::getTotalMarks).reversed()).limit(3).collect(Collectors.toList());
	}


	//range

	public List<Results> rangeBetService(int a, int b) {
		return  dao.rangeBet(a,b).stream().filter(x-> x.getTotalMarks() >=a && x.getTotalMarks() <=b).collect(Collectors.toList());
	}





	public List<Results> srGetService() {
		// TODO Auto-generated method stub
		return dao.srGetServices();
	}





	

}
