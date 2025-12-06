package com.example.demo.businesslogic;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.request.EmployeeRequest;
import com.example.demo.request.Request2;
import com.example.demo.response.Data2;
import com.example.demo.response.EmployeeResponse;
import com.example.demo.response.GetEmployeeDetails;
import com.example.demo.response.Response2;

@Component
public class BusinessLogic {
	
	@Value("${create.url}")
	public String url;
	
	@Value("${getEmp.url}")
	public String EmpURL;
	
	@Autowired
	RestTemplate restTemplate ;

	public EmployeeResponse create(EmployeeRequest empReq) {
		
		EmployeeResponse empRes=new EmployeeResponse();
		
		empRes=restTemplate.postForObject(url, empReq, EmployeeResponse.class);
		
		return empRes;
		
	}

	public GetEmployeeDetails getEmployeeDetails(int id) {
		
		GetEmployeeDetails getEmp = new GetEmployeeDetails();
		
		String getEmpURL= EmpURL+id;
		
		System.out.println(getEmpURL);
		
		getEmp= restTemplate.getForObject(getEmpURL, GetEmployeeDetails.class);
		
		return getEmp;
	}

	public Response2 student(Request2 std) {
		
		Response2 student =new Response2();
		if(std.getName().isEmpty() || std.getName().isBlank()) {
			student.setMessage("Name should not be blank");	
			return student;
		}
		Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
		Matcher matcher = pattern.matcher(std.getName());
		boolean isSpecialCharacter = matcher.find();
		if(isSpecialCharacter) {
			student.setMessage("Name should not contains special char");
			return student;
		}
		else {
			if(std.getAddress().equals("Kolkata")) {
				Data2 data = new Data2();
			student.setStatus("Success");
			data.setId(std.getId());
			data.setAddress(std.getAddress());
			data.setName(std.getName());
			student.setData(data);
			student.setMessage("Data added");
			}
			else {
				student.setStatus("Failed");
				student.setMessage("Data not added");
			}
		}
		
		return student;
	}
	

}
