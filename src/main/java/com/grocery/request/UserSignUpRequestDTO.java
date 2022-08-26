package com.grocery.request;

import lombok.Data;

@Data
public class UserSignUpRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String password;
    private String confirmPassword;
    private String status;
    private String gender;
    private String avatar;
    private String deviceToken;
    private String deviceType;
    private String socialId;
    private String role;
}
