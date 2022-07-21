package com.grocery.service;


import com.grocery.entity.AuthRequest;
import com.grocery.entity.MobileNumberRequest;
import com.grocery.entity.Users;
import com.grocery.repository.UserRepository;
import com.grocery.request.UserRquestDTO;
import com.grocery.response.UserDTO;
import com.grocery.util.JwUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    JwUtil jwUtil;

    // get
    public List<UserDTO> userList() {
       List<Users> users = userRepository.findAll();
       List<UserDTO> userDTOS = new ArrayList<>();
       users.forEach(user -> {
           UserDTO dto = new UserDTO();
           dto.setUserName(user.getUserName());
           userDTOS.add(dto);
       });
       return userDTOS;
    }

    // create
    public String updateOTP(MobileNumberRequest request) {
        Users user = userRepository.findByMobileNumber(request.getMobileNumber());
        user.setOtp("1234");
        userRepository.save(user);
        return "OTP sent successfully.";
    }

    public String authenticateUser(AuthRequest request) throws Exception {
        Users user = userRepository.findByMobileNumber(request.getMobileNumber());
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getMobileNumber(), request.getOtp()));
        } catch (Exception exception) {
            throw new Exception("Invalid Username/Password");
        }
        return jwUtil.generateToken(request.getUserName());
    }


    // update
    public String userUpdate(UserRquestDTO user) {
        /*userRepository
                .findById(user.getId())
                .ifPresentOrElse(user1 -> {
                    user1.setUserName(user.getEmail());
                    userRepository.save(user1);
                }, () -> {
                    throw new RuntimeException("Not found");
                });*/
        return "updated";
    }


    //delete
    public String delete(Integer id) {
       /* userRepository
                .findById(id)
                .ifPresentOrElse(user1 -> {
                    userRepository.delete(user1);
                }, () -> {
                    throw new RuntimeException("Not found");
                });*/
        return "deleted";
    }
}
