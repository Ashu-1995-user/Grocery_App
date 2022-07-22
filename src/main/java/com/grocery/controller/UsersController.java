package com.grocery.controller;

import com.grocery.request.AddressUpdateRequestDTO;
import com.grocery.request.UserSignUpRequestDTO;
import com.grocery.request.UserUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.UserSignUpService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/user")
@Api(value = "user")
public class UsersController {

    @Autowired
    UserSignUpService userSignUpService;

    @ApiOperation(value = "New User SignUp", notes = "${UserSignUpController.userSignUpAction}")
    @PostMapping("/register")
    public CommonResponseDTO userSignUpAction(
            @ApiParam(name = "UserDetails", value = "New user details", required = true)
            @RequestBody UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        return userSignUpService.newUserSignUp(userSignUpRequestDTO);
    }

    @ApiOperation(value = "Fetch existing user details", notes = "${UserSignUpController.getUserAction}")
    @GetMapping("/getDetails")
    public CommonResponseDTO getUserAction(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam(name = "userId") String userId) throws Exception {
        return userSignUpService.getUserDetails(userId);
    }

    @ApiOperation(value = "update existing user profile", notes = "${UserSignUpController.upadateUserAction}")
    @PutMapping("/update")
    public CommonResponseDTO upadateUserAction(
            @ApiParam(name = "UserUpdateDetails", value = "user details for update", required = true)
            @RequestBody UserUpdateRequestDTO userUpdateRequestDTO) throws Exception {
        return userSignUpService.updateUserDetails(userUpdateRequestDTO);
    }

    @ApiOperation(value = "Fetch list of addresses for a user", notes = "${UserSignUpController.getAddresses}")
    @GetMapping("/getAddresses")
    public CommonResponseDTO getAddresses(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam(name = "userId") String userId) throws Exception {
        return userSignUpService.getActiveAddresses(userId);
    }

    @ApiOperation(value = "update existing user address", notes = "${UserSignUpController.upadateAddressAction}")
    @PutMapping("/updateAddress")
    public CommonResponseDTO upadateAddressAction(
            @ApiParam(name = "UserUpdateDetails", value = "address details for update", required = true)
            @RequestBody AddressUpdateRequestDTO addressUpdateRequestDTO) throws Exception {
        return userSignUpService.updateAddressDetails(addressUpdateRequestDTO);
    }
}
