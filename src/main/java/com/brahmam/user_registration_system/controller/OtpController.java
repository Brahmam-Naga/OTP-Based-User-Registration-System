package com.brahmam.user_registration_system.controller;
import com.brahmam.user_registration_system.dto.RegistrationRequest;
import com.brahmam.user_registration_system.entity.User;
import com.brahmam.user_registration_system.service.OtpService;
import com.brahmam.user_registration_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/otp")

public class OtpController {
    @Autowired
    private OtpService otpService;
    @Autowired
    private UserService userService;
    @PostMapping("/send")
    public String sendOtp(@RequestParam String mobileNumber)
    {
        otpService.generateOtp(mobileNumber);

        return "OTP generated successfully";
    }
    @PostMapping("/verify")
    public String verifyOtp(@RequestBody RegistrationRequest request)
    {


        boolean verified = otpService.verifyOtp(request.getMobileNumber(),request.getOtp());
        if(!verified)
            return "Invalid OTP";
        User user = new User();
        user.setName(request.getName());
        user.setGender(request.getGender());
        user.setAddress(request.getAddress());
        user.setMobileNumber(request.getMobileNumber());

        userService.saveUser(user);

        return "Registration Successful";

    }
}
