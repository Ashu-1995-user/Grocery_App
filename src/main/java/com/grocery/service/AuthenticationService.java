package com.grocery.service;


import com.grocery.entity.AuthRequest;
import com.grocery.entity.Users;
import com.grocery.exception.AppException;
import com.grocery.model.MobileNumberRequest;
import com.grocery.repository.UserRepository;
import com.grocery.response.AuthenticationResponse;
import com.grocery.response.CommonResponseDTO;
import com.grocery.util.JwUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    JwUtil jwUtil;

    public CommonResponseDTO authenticate(MobileNumberRequest request) {
        Users user = userRepository.findByMobileNumber(request.getMobileNumber());
        user.setOtp("1234");
        userRepository.save(user);
        return CommonResponseDTO.builder()
                .code(200)
                .message("OTP sent successfully.")
                .build();
    }

    public AuthenticationResponse authenticateUser(AuthRequest request) {
        Users user = userRepository.findByMobileNumber(request.getMobileNumber());
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), request.getOtp()));
        } catch (Exception exception) {
            throw new AppException(exception.getMessage(), HttpStatus.UNAUTHORIZED);
        }
        /*return CommonResponseDTO<AuthenticationResponse>.builder()
                .code(200)
                .message("OTP sent successfully.")
                .build();*/
        AuthenticationResponse response = new AuthenticationResponse();
        response.setToken(jwUtil.generateToken(user.getUserName()));
        response.setMessage("User Login Successfully.");
        return response;
    }

}
