package com;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;




@RestController
public class RestTeplateControllerClass {
	
	@Autowired
	RestTemplate restTemplate;
	@GetMapping("/value")
	public String get() {
		String  url ="http://localhost:7079/greeetings";
		
        ResponseEntity<String> as = restTemplate.exchange(url, HttpMethod.GET, null, String.class);	
       String b =as.getBody();
       
       return b;
}

	@GetMapping("/findMax")
	public int getMax() {
		String  url ="http://localhost:7079/findmax/{a}/{b}";
		Map<String, Integer> parmas = new HashMap<>();
		parmas.put("a",10);
        parmas.put("b",20);
		ResponseEntity<Integer> ab= restTemplate.exchange(url, HttpMethod.GET, null, Integer.class,parmas);	
       // int ba= ab.getBody();
        return ab.getBody();

		}
	
//	@GetMapping("/findMaxLength")
//	public String getMaxLength() {
//		
//		String  url ="http://localhost:7079/findMax/{name1}/{name2}";	
//		
//		Map<String ,String>  strParamas = new HashMap<>();
//		strParamas.put("name1", "Prasanth");
//		strParamas.put("name2","ShivaShivaPrasanth");
//		
//        ResponseEntity<String> as = restTemplate.exchange(url, HttpMethod.GET, null, String.class,strParamas);
//        return as.getBody();
//
//		
//		
//	
//	}
//	
	// this way to correct
	@GetMapping("/findMaxLength/{names1}/{names2}")
	public String getMaxLength(@PathVariable String names1,@PathVariable String names2 ) {
		
	    String url = "http://localhost:7079/findMax/" + names1 + "/" + names2;		
		
        ResponseEntity<String> as = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
        return as.getBody();

		
		
	
	}

	@GetMapping("/Webs")
	public String  getLogin(@RequestParam String name ,@RequestParam String password)
	{
	    String url = "http://localhost:7079/webpagelogin?name=" + name + "&password=" + password;
	    ResponseEntity<String> as = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
        return as.getBody();
//http://localhost:8080/Webs?name=Prasanth&password=sample123


	}
	@GetMapping("/Pali") 
	public String getPaliorNotPali(@RequestParam String name)  {
		String  url ="http://localhost:7079/Palindrome?name="+name; // parmeter should  same ass cliensclass 
		ResponseEntity<String> as = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
        return as.getBody();
		
	}
	
	
	
	@GetMapping("/getObj") 
	public  List<PojoClass>  getall() {
		
		String url ="http://localhost:8085/api/get/getvalue";
		
		ResponseEntity<List<PojoClass>> response = restTemplate.exchange(
		        url,
		        HttpMethod.GET,
		        null,
		        new ParameterizedTypeReference<List<PojoClass>>() {}
		);

		List<PojoClass> ps = response.getBody();

		
		return ps;
	}
	
	 
   @GetMapping("/getSecondMax")
	public PojoClass getSecondMax() {
	    String url = "http://localhost:8085/api/get/seconMax";

	    ResponseEntity<PojoClass> response = restTemplate.exchange(
	        url,
	        HttpMethod.GET,
	        null,
	        new ParameterizedTypeReference<PojoClass>() {}
	    );

	    return response.getBody();
	}
   

//brand

   
   @GetMapping("/getBrand")
   public List<String> getbrand() {
       String url = "http://localhost:8085/api/get/brand";

       ResponseEntity<List<String>> response = restTemplate.exchange(
           url,
           HttpMethod.GET,
           null,
           new ParameterizedTypeReference<List<String>>() {}
       );

       return response.getBody();
   }

   
	
}
