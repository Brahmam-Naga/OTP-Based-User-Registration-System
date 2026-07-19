package com.brahmam.user_registration_system.dto;

public class OtpVerifyDTO {
    private String mobileNumber;
    private String otp;

    public OtpVerifyDTO()
    {

    }
    public OtpVerifyDTO(String mobileNumber, String otp)
    {
        this.mobileNumber = mobileNumber;
        this.otp = otp;
    }
    public String getMobileNumber()
    {
        return mobileNumber;
    }
    public void setMobileNumber(String mobileNumber)
    {
        this.mobileNumber = mobileNumber;
    }
    public String getOtp()
    {
        return otp;
    }
    public void setOtp(String otp)
    {
        this.otp = otp;
    }
}
