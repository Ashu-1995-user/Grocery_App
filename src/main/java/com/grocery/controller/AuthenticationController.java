package com.grocery.controller;

import com.grocery.entity.AuthRequest;
import com.grocery.model.MobileNumberRequest;
import com.grocery.response.AuthenticationResponse;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.AuthenticationService;
import com.grocery.util.JwUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;


@RestController
public class AuthenticationController {

    @Autowired
    private JwUtil jwUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    AuthenticationService userService;

    @GetMapping("/user")
    public  String welcomeUser(){
        return "sdfsdf";
    }

    @PostMapping("/authenticate")
    public CommonResponseDTO authentication(@RequestBody MobileNumberRequest request) {
       return userService.authenticate(request);
    }

    @PostMapping("/verifyOTP")
    public AuthenticationResponse verifyOTP(@RequestBody AuthRequest authRequest) {
        return userService.authenticateUser(authRequest);
    }
}
