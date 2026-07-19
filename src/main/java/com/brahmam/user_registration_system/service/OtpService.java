package com.brahmam.user_registration_system.service;

import com.brahmam.user_registration_system.model.OtpData;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service

public class OtpService {
    private final Map<String,OtpData> otpStorage = new HashMap<>();
    public String generateOtp(String mobileNumber) {
        Random random = new Random();
        String otp = String.format("%06d", random.nextInt(1000000));
        otpStorage.put(mobileNumber, new OtpData(otp, LocalDateTime.now()));
        System.out.println("OTP for " + mobileNumber + ": " + otp);
        return otp;
    }
    public boolean verifyOtp(String mobileNumber,String enteredOtp)
    {
        OtpData otpData = otpStorage.get(mobileNumber);
        if(otpData == null)
        {
            return false;
        }


        if(LocalDateTime.now().isAfter(otpData.getGeneratedTime().plusMinutes(5)))
        {
            otpStorage.remove(mobileNumber);
            System.out.println("OTP Expired for"+ mobileNumber);
            return false;
        }
        if(otpData.getOtp().equals(enteredOtp))
        {
            otpStorage.remove(mobileNumber);
            return true;
        }
        return false;

    }


}
