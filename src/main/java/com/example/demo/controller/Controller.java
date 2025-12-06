package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.businesslogic.BusinessLogic;
import com.example.demo.request.EmployeeRequest;
import com.example.demo.request.Request2;
import com.example.demo.response.EmployeeResponse;
import com.example.demo.response.GetEmployeeDetails;
import com.example.demo.response.Response2;


@RestController
public class Controller {
	
	@Autowired
	BusinessLogic busiessLogic;
	
	@PostMapping(value="/name/Rahul" )
	public  EmployeeResponse create( @RequestBody EmployeeRequest empReq) {
		
		EmployeeResponse empRes=new EmployeeResponse();
		
		empRes =busiessLogic.create(empReq);
		return empRes;
				
	}

	@GetMapping(value = "/employee/{id}")
	public GetEmployeeDetails getEmployee(@PathVariable(value = "id") int id) {
		
		GetEmployeeDetails getEmployeeDetails = new GetEmployeeDetails() ;
		
		getEmployeeDetails=busiessLogic.getEmployeeDetails(id);
		
		return getEmployeeDetails;
		
	}
	
	@PostMapping(value="/student")
	public Response2 student(@RequestBody Request2 std) {
		
		Response2 student =new Response2();
		
		student =busiessLogic.student(std);
		
		return student;
	}
	
	 
	
	
	public String dbconnection() {
		
		return "Connecting to the data base ....";
	}
	
	
	public String show() {
		
		return "Setting the proxy ...";
	}
	
	
	public int add(int a ,int b) {
		
		return  (a+b);
	}
	
	public boolean compare(int a ,int b) {
		
		return a==b;
		
	}
	
	

}
