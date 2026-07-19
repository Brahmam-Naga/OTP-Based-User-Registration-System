package com.brahmam.user_registration_system.service;

import com.brahmam.user_registration_system.entity.User;
import com.brahmam.user_registration_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class UserService {

    @Autowired
    private UserRepository userRepository;
    public User saveUser(User user){

        return userRepository.save(user);
    }
}
