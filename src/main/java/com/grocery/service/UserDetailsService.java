package com.grocery.service;

import com.grocery.entity.Users;
import com.grocery.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException{
        Users user = userRepository.findByMobileNumber(userName);
        return new org.springframework.security.core.userdetails.User(user.getMobileNumber(), user.getOtp(), new ArrayList<>());
    }
}
