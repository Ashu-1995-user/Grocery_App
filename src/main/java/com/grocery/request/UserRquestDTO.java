package com.grocery.request;

import lombok.Data;

@Data
public class UserRquestDTO {

    private Integer id;

    private String email;

    private String password;

    private String firstName;

    private String lastName;
}
