package com.grocery.controller;

import com.grocery.request.UserSignUpRequestDTO;
import com.grocery.service.UserSignUpService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/grocery")
@Api(value = "grocery")
public class UsersController {

    @Autowired
    UserSignUpService userSignUpService;

    @ApiOperation(value = "New User SignUp", notes = "${UserSignUpController.userSignUpAction}")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success"),
            @ApiResponse(code = 400, message = "Client error"),
            @ApiResponse(code = 500, message = "Server error")})
    @PostMapping("/userSignUp")
    public String userSignUpAction(
            @ApiParam(name = "UserDetails", value = "New user details", required = true)
            @RequestBody UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        return userSignUpService.newUserSignUp(userSignUpRequestDTO);
    }

  /*  @ApiOperation(value = "Fetch existing user details", notes = "${UserSignUpController.getUserAction}")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success"),
            @ApiResponse(code = 400, message = "Client error"),
            @ApiResponse(code = 500, message = "Server error")})
    @PostMapping("/getUserDetails")
    public Users getUserAction(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam Integer userId) throws Exception {
        return userSignUpService.getUserDetails(userId);
    }

    @ApiOperation(value = "update existing user profile", notes = "${UserSignUpController.upadateUserAction}")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success"),
            @ApiResponse(code = 400, message = "Client error"),
            @ApiResponse(code = 500, message = "Server error")})
    @PutMapping("/updateUser")
    public String upadateUserAction(
            @ApiParam(name = "UserDetails", value = "user details for update", required = true)
            @RequestBody UserUpdateRequestDTO userUpdateRequestDTO) throws Exception {
        return userSignUpService.updateUserDetails(userUpdateRequestDTO);
    }*/
}
