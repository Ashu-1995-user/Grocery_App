package com.grocery.request;

import lombok.Data;

@Data
public class UserUpdateRequestDTO {

    private String userId;
    private String firstName;
    private String lastName;
    private String password;
    private String confirmPassword;
    private String status;
    private String gender;
    private String avatar;
    private String socialId;

}
