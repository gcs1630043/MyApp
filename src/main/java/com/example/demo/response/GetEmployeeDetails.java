package com.example.demo.response;

public class GetEmployeeDetails {
	
	private String status;
	
	private EmpData data;
	
	private String message;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public EmpData getData() {
		return data;
	}

	public void setData(EmpData data) {
		this.data = data;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	

}
