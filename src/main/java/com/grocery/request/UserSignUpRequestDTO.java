package com.grocery.request;

import com.grocery.enums.Gender;
import com.grocery.enums.Role;
import lombok.Data;

@Data
public class UserSignUpRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private Gender gender;
    private String avatar;
    private String deviceToken;
    private String deviceType;
    private String socialId;
    private Role role;
}
