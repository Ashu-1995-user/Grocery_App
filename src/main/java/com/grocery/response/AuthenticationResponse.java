package com.grocery.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.grocery.entity.Users;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthenticationResponse {
    private String message;
    private String token;
    private Users user;
}
