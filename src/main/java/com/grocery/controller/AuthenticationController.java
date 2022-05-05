package com.grocery.controller;

import com.grocery.entity.AuthRequest;
import com.grocery.entity.MobileNumberRequest;
import com.grocery.service.UserService;
import com.grocery.util.JwUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {

    @Autowired
    private JwUtil jwUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    UserService userService;

    @GetMapping("/user")
    public  String welcomeUser(){
        return "sdfsdf";
    }

    @PostMapping("/authenticate")
    public String authentication(@RequestBody MobileNumberRequest request) {
       return userService.updateOTP(request);
    }

    @PostMapping("/verifyOTP")
    public String verifyOTP(@RequestBody AuthRequest authRequest) throws Exception {
        /*try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));
        }catch (Exception exception){
            throw new Exception("Invalid Username/Password");
        }*/
        return userService.authenticateUser(authRequest);
    }




}
