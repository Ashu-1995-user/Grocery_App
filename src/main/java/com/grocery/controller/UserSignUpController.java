package com.grocery.controller;

import com.grocery.config.SwaggerDocumentation;
import com.grocery.request.UserSignUpRequestDTO;
import com.grocery.service.UserSignUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("grocery")
@SwaggerDocumentation
public class UserSignUpController {

    @Autowired
    UserSignUpService userSignUpService;

    @PostMapping("/UserSignUp")
    public String userSignUpAction(@RequestBody UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        return userSignUpService.newUserSignUp(userSignUpRequestDTO);
    }
}
