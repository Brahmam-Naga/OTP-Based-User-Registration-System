package com.brahmam.user_registration_system.model;
import java.time.LocalDateTime;

public class OtpData {
    private String otp;
    private LocalDateTime generatedTime;

    public OtpData(String otp,LocalDateTime generatedTime)
    {
        this.otp = otp;
        this.generatedTime = generatedTime;
    }
    public String getOtp(){
        return otp;
    }
    public LocalDateTime getGeneratedTime(){
        return generatedTime;
    }

}
