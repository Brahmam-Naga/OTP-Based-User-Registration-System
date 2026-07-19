package com.brahmam.user_registration_system.dto;

public class OtpRequestDTO {
    private String mobileNumber;
    public OtpRequestDTO()
    {

    }
    public OtpRequestDTO(String mobileNumber)
    {
        this.mobileNumber = mobileNumber;
    }
    public String getMobileNUmber()
    {
        return mobileNumber;
    }
    public void setMobileNumber(String mobileNumber)
    {
        this.mobileNumber = mobileNumber;
    }
}
