package com.brahmam.user_registration_system.dto;

public class RegistrationRequest {
    private String name;
    private String gender;
    private String address;
    private String mobileNumber;
    private String otp;

    public RegistrationRequest()
    {

    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getGender()
    {
        return gender;
    }

    public void  setGender(String gender)
    {
        this.gender = gender;
    }

    public String getAddress()
    {
        return address;
    }
    public void setAddress(String address)
    {
        this.address = address;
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
