package com.otp.poc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.otp.poc.dto.ApiResponse;
import com.otp.poc.service.OtpService;

@CrossOrigin
@RestController
@RequestMapping("/api/otp")
public class OtpController {

	private final OtpService otpService;

	public OtpController(OtpService otpService) {
		this.otpService = otpService;
	}

	@PostMapping("/send")
	public ResponseEntity<ApiResponse> sendOtp(@RequestParam String phoneNumber) {
		otpService.generateOtp(phoneNumber);
		return new ResponseEntity<>(new ApiResponse("OTP sent successfully!",null),HttpStatus.OK);
	}

	@PostMapping("/verify")
	public ResponseEntity<ApiResponse> verifyOtp(@RequestParam String phoneNumber, @RequestParam String otp) {
		boolean isValid = otpService.validateOtp(phoneNumber, otp);
		return new ResponseEntity<>( new ApiResponse(isValid ? "OTP verified successfully!" : "Invalid OTP!",null),HttpStatus.OK);
	}
}
