package com.grocery.service;

import com.grocery.entity.Users;
import com.grocery.enums.IsNotification;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.UserRepository;
import com.grocery.request.UserSignUpRequestDTO;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserSignUpService {

    @Autowired
    UserRepository userRepository;

    public String newUserSignUp(UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        try {
            Users users = Users.builder()
                    .firstName(userSignUpRequestDTO.getFirstName())
                    .lastName(userSignUpRequestDTO.getLastName())
                    .userName(userSignUpRequestDTO.getEmail())
                    .email(userSignUpRequestDTO.getEmail())
                    .mobileNumber(userSignUpRequestDTO.getMobileNumber())
                    .gender(userSignUpRequestDTO.getGender().name())
                    .avatar(userSignUpRequestDTO.getAvatar())
                    .isVerified(0)
                    .enableNotification(IsNotification.DISABLE.getStatus())
                    .deviceToken(userSignUpRequestDTO.getDeviceToken())
                    .deviceType(userSignUpRequestDTO.getDeviceType())
                    .socialId(userSignUpRequestDTO.getSocialId())
                    .role(userSignUpRequestDTO.getRole().name())
                    .status(Status.ACTIVE.name())
                    .created(new DateTime())
                    .modified(new DateTime())
                    .build();

            userRepository.save(users);
        } catch (Exception exception) {
            System.err.println("Exception in newUserSignUp() : " + exception.getMessage());
            throw new Exception("Unable to add new user");
        }
        return "Successfully added new user";
    }
}
