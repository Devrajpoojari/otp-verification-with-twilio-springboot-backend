package com.otp.poc.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class OtpService {

	@Value("${twilio.phone.number}")
	private String twilioPhoneNumber;

	private Map<String, OtpData> otpStorage = new HashMap<>();

	public String generateOtp(String phoneNumber) {
		String otp = String.valueOf(new Random().nextInt(900000) + 100000);

		// Expiry: 5 minutes from now
		LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);
		otpStorage.put(phoneNumber, new OtpData(otp, expiryTime));

		sendSms(phoneNumber, otp);

		return otp;
	}

	private void sendSms(String phoneNumber, String otp) {
	    String messageBody = "Your OTP is: " + otp + " (valid for 5 minutes)";

	    Message message = Message.creator(
	            new PhoneNumber("+91" + phoneNumber),   // TO: user’s Indian number
	            new PhoneNumber(twilioPhoneNumber),     // FROM: Twilio number (as-is)
	            messageBody
	    ).create();

	    System.out.println("Twilio SMS Sent. SID: " + message.getSid());
	}


	public boolean validateOtp(String phoneNumber, String otp) {
		OtpData otpData = otpStorage.get(phoneNumber);

		if (otpData == null) {
			return false; // No OTP generated
		}

		// Check expiry
		if (LocalDateTime.now().isAfter(otpData.getExpiryTime())) {
			otpStorage.remove(phoneNumber); // clear expired OTP
			return false;
		}

		// Check match
		boolean isValid = otp.equals(otpData.getOtp());
		if (isValid) {
			otpStorage.remove(phoneNumber); // clear OTP once verified
		}
		return isValid;
	}

	// Helper class to store OTP and expiry
	private static class OtpData {
		private String otp;
		private LocalDateTime expiryTime;

		public OtpData(String otp, LocalDateTime expiryTime) {
			this.otp = otp;
			this.expiryTime = expiryTime;
		}

		public String getOtp() {
			return otp;
		}

		public LocalDateTime getExpiryTime() {
			return expiryTime;
		}
	}
}
