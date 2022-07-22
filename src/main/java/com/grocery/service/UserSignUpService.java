package com.grocery.service;

import com.grocery.entity.Users;
import com.grocery.enums.Status;
import com.grocery.repository.UserRepository;
import com.grocery.request.UserSignUpRequestDTO;
import com.grocery.request.UserUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class UserSignUpService {

    @Autowired
    UserRepository userRepository;

    public CommonResponseDTO newUserSignUp(UserSignUpRequestDTO userSignUpRequestDTO) throws Exception {
        try {
            Users users = Users.builder()
                    .firstName(userSignUpRequestDTO.getFirstName())
                    .lastName(userSignUpRequestDTO.getLastName())
                    .userName(userSignUpRequestDTO.getEmail())
                    .email(userSignUpRequestDTO.getEmail())
                    .mobileNumber(userSignUpRequestDTO.getMobileNumber())
                    .gender(userSignUpRequestDTO.getGender())
                    .avatar(userSignUpRequestDTO.getAvatar())
                    .isVerified(0)
                    .enableNotification(0)
                    .deviceToken(userSignUpRequestDTO.getDeviceToken())
                    .deviceType(userSignUpRequestDTO.getDeviceType())
                    .socialId(userSignUpRequestDTO.getSocialId())
                    .role(userSignUpRequestDTO.getRole())
                    .status(Status.ACTIVE.name())
                    .created(new Date())
                    .modified(new Date())
                    .build();

            userRepository.save(users);
        } catch (Exception exception) {
            System.err.println("Exception in newUserSignUp() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new user").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new user").build();
    }

    public CommonResponseDTO getUserDetails(String userId) throws Exception {
        try {
            Optional<Users> users = userRepository.findById(userId);
            if (users.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned user details")
                        .data(users.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("Invalid user id")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getUserDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching user details").build();
        }
    }

    public CommonResponseDTO updateUserDetails(UserUpdateRequestDTO userUpdateRequestDTO) throws Exception {
        try {

            if (userUpdateRequestDTO.getUserId() != null && userUpdateRequestDTO.getUserId() != "") {
                Optional<Users> userOptional = userRepository.findById(userUpdateRequestDTO.getUserId());
                if (userOptional.isPresent()) {
                    Users users = userOptional.get();
                    users.setFirstName(userUpdateRequestDTO.getFirstName());
                    users.setLastName(userUpdateRequestDTO.getLastName());
                    users.setAvatar(userUpdateRequestDTO.getAvatar());
                    users.setGender(userUpdateRequestDTO.getGender());
                    users.setSocialId(userUpdateRequestDTO.getSocialId());
                    users.setModified(new Date());
                    userRepository.save(users);
                } else
                    return CommonResponseDTO.builder().code(500).message("Invalid user id").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid user id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateUserDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating user details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated user profile").build();
    }

}
