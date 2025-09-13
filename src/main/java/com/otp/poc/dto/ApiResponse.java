package com.otp.poc.dto;

public class ApiResponse {
	
	private String message;
	
	private Object result;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getResult() {
		return result;
	}

	public void setResult(Object result) {
		this.result = result;
	}

	public ApiResponse(String message, Object result) {
		super();
		this.message = message;
		this.result = result;
	}

	public ApiResponse() {
		super();
	}
	
	

}
