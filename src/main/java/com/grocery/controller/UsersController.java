package com.grocery.controller;

import com.grocery.request.*;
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

    @ApiOperation(value = "New User SignUp", notes = "${UsersController.userSignUpAction}")
    @PostMapping("/register")
    public CommonResponseDTO userSignUpAction(
            @ApiParam(name = "UserDetails", value = "New user details", required = true)
            @RequestBody UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        return usersService.newUserSignUp(userSignUpRequestDTO);
    }

    @ApiOperation(value = "Fetch existing user details", notes = "${UsersController.getUserAction}")
    @GetMapping("/getDetails")
    public CommonResponseDTO getUserAction(
            @ApiParam(name = "mobile", value = "mobile", required = true)
            @RequestParam(name = "mobile") String mobile) throws Exception {
        return usersService.getUserDetails(mobile);
    }
    @ApiOperation(value = "Fetch existing user details", notes = "${UsersController.getUserAction}")
    @GetMapping("/getAllDetails")
    public CommonResponseDTO getcUserDetails() throws Exception {
        return usersService.getAllDetails();
    }

    @ApiOperation(value = "update existing user profile", notes = "${UsersController.upadateUserAction}")
    @PutMapping("/update")
    public CommonResponseDTO updateUserAction(
            @ApiParam(name = "UserUpdateDetails", value = "user details for update", required = true)
            @RequestBody UserUpdateRequestDTO userUpdateRequestDTO) throws Exception {
        return usersService.updateUserDetails(userUpdateRequestDTO);
    }
    @ApiOperation(value = "change Status of user profile", notes = "${UsersController.updateUserStatus}")
    @PutMapping("/setStatus")
    public CommonResponseDTO updateUserStatus(
            @ApiParam(name = "UserUpdateDetails", value = "user details for update", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception
    {
        return usersService.updateUserStatusDetails(statusUpdateRequestDTO);
    }
    @ApiOperation(value = "delete existing user profile", notes = "${UsersController.deleteUser}")
    @DeleteMapping("/delete")
    public CommonResponseDTO deleteUser(@RequestParam String id) throws Exception
    {
        return usersService.deleteUserDetails(id);
    }


    @ApiOperation(value = "Add new Address", notes = "${UsersController.addressDetails}")
    @PostMapping("/addAddress")
    public CommonResponseDTO addressDetails(
            @ApiParam(name = "addressDetails", value = "Add new Address", required = true)
            @RequestBody AddressRequestDTO addressDTO) throws Exception {
        return usersService.newAddressDetails(addressDTO);
    }

    @ApiOperation(value = "Fetch list of addresses for a user", notes = "${UsersController.getAddresses}")
    @GetMapping("/getAddresses")
    public CommonResponseDTO getAddresses(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam(name = "userId") String userId) throws Exception {
        return usersService.getActiveAddresses(userId);
    }

    @ApiOperation(value = "update existing user address", notes = "${UsersController.upadateAddressAction}")
    @PutMapping("/updateAddress")
    public CommonResponseDTO upadateAddressAction(
            @ApiParam(name = "UserUpdateDetails", value = "address details for update", required = true)
            @RequestBody AddressUpdateRequestDTO addressUpdateRequestDTO) throws Exception {
        return usersService.updateAddressDetails(addressUpdateRequestDTO);
    }
    @ApiOperation(value = "delete existing Address profile", notes = "${UsersController.deleteAddress}")
    @DeleteMapping ("/deleteAddress")
    public CommonResponseDTO deleteAddress(
            @ApiParam(name = "deleteAddress", value = "Delete Address", required = true)
            @RequestParam String id) throws Exception
    {
        return usersService.deleteAddressDetails(id);
    }
    @ApiOperation(value = "change Status of Address profile", notes = "${UsersController.updateAddressStatus}")
    @PutMapping("/setAddressStatus")
    public CommonResponseDTO updateAddressStatus(
            @ApiParam(name = "UserUpdateDetails", value = "Address details for update Status", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception
    {
        return usersService.updateAddressStatusDetails(statusUpdateRequestDTO);
    }
}
