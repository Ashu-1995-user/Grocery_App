package com.grocery.controller;

import com.grocery.request.AddressRequestDTO;
import com.grocery.request.AddressUpdateRequestDTO;
import com.grocery.request.UserSignUpRequestDTO;
import com.grocery.request.UserUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.UsersService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/user")
@Api(value = "user")
public class UsersController {

    @Autowired
    UsersService usersService;

    @ApiOperation(value = "New User SignUp", notes = "${UserSignUpController.userSignUpAction}")
    @PostMapping("/register")
    public CommonResponseDTO userSignUpAction(
            @ApiParam(name = "UserDetails", value = "New user details", required = true)
            @RequestBody UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        return usersService.newUserSignUp(userSignUpRequestDTO);
    }

    @ApiOperation(value = "Fetch existing user details", notes = "${UserSignUpController.getUserAction}")
    @GetMapping("/getDetails")
    public CommonResponseDTO getUserAction(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam(name = "userId") String userId) throws Exception {
        return usersService.getUserDetails(userId);
    }

    @ApiOperation(value = "update existing user profile", notes = "${UserSignUpController.upadateUserAction}")
    @PutMapping("/update")
    public CommonResponseDTO upadateUserAction(
            @ApiParam(name = "UserUpdateDetails", value = "user details for update", required = true)
            @RequestBody UserUpdateRequestDTO userUpdateRequestDTO) throws Exception {
        return usersService.updateUserDetails(userUpdateRequestDTO);
    }

    @PutMapping("/delete/{id}")
    public CommonResponseDTO deleteUser(@PathVariable String id) throws Exception
    {
        return usersService.deleteUserDetails(id);
    }


    @ApiOperation(value = "Add new Address", notes = "${UserSignUpController.addressDetails}")
    @PostMapping("/addAddress")
    public CommonResponseDTO addressDetails(
            @ApiParam(name = "addressDetails", value = "Add new Address", required = true)
            @RequestBody AddressRequestDTO addressDTO) throws Exception {
        return usersService.newAddressDetails(addressDTO);
    }

    @ApiOperation(value = "Fetch list of addresses for a user", notes = "${UserSignUpController.getAddresses}")
    @GetMapping("/getAddresses")
    public CommonResponseDTO getAddresses(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam(name = "userId") String userId) throws Exception {
        return usersService.getActiveAddresses(userId);
    }

    @ApiOperation(value = "update existing user address", notes = "${UserSignUpController.upadateAddressAction}")
    @PutMapping("/updateAddress")
    public CommonResponseDTO upadateAddressAction(
            @ApiParam(name = "UserUpdateDetails", value = "address details for update", required = true)
            @RequestBody AddressUpdateRequestDTO addressUpdateRequestDTO) throws Exception {
        return usersService.updateAddressDetails(addressUpdateRequestDTO);
    }

    @PutMapping("/deleteAddress/{id}")
    public CommonResponseDTO deleteAddress(@PathVariable String id) throws Exception
    {
        return usersService.deleteAddressDetails(id);
    }
}
