package com.grocery.service;

import com.grocery.entity.Addresses;
import com.grocery.entity.Users;
import com.grocery.enums.Status;
import com.grocery.repository.AddressesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.AddressUpdateRequestDTO;
import com.grocery.request.UserSignUpRequestDTO;
import com.grocery.request.UserUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UserSignUpService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    AddressesRepository addressesRepository;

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
            Optional<Users> users = userRepository.findByIdAndStatus(userId, Status.ACTIVE.name());
            if (users.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned user details")
                        .data(users.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No such active user exist")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getUserDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching user details").build();
        }
    }

    public CommonResponseDTO updateUserDetails(UserUpdateRequestDTO userUpdateRequestDTO) throws Exception {
        try {

            if (userUpdateRequestDTO.getUserId() != null && userUpdateRequestDTO.getUserId() != "") {
                Optional<Users> userOptional = userRepository.findByIdAndStatus(userUpdateRequestDTO.getUserId(), Status.ACTIVE.name());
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
                    return CommonResponseDTO.builder().code(500).message("No such active user exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid user id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateUserDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating user details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated user profile").build();
    }

    public CommonResponseDTO getActiveAddresses(String userId) throws Exception {
        try {
            Optional<List<Addresses>> addressList = addressesRepository.findByUsersIdAndStatus(userId, Status.ACTIVE.name());
            if (addressList.isPresent() && !addressList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned address list")
                        .data(addressList.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No address submitted for user")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getActiveAddresses() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching addresses").build();
        }
    }

    public CommonResponseDTO updateAddressDetails(AddressUpdateRequestDTO addressUpdateRequestDTO) throws Exception {
        try {

            if (addressUpdateRequestDTO.getAddressId() != null && addressUpdateRequestDTO.getAddressId() != "") {
                Optional<Addresses> addressOptional = addressesRepository.findByIdAndStatus(addressUpdateRequestDTO.getAddressId(), Status.ACTIVE.name());
                if (addressOptional.isPresent()) {
                    Addresses address = addressOptional.get();
                    address.setArea(addressUpdateRequestDTO.getArea());
                    address.setStreet(addressUpdateRequestDTO.getStreet());
                    address.setCity(addressUpdateRequestDTO.getCity());
                    address.setState(addressUpdateRequestDTO.getState());
                    address.setFlatNo(addressUpdateRequestDTO.getFlatNo());
                    address.setBuildingName(addressUpdateRequestDTO.getBuildingName());
                    address.setLandmark(addressUpdateRequestDTO.getLandmark());
                    address.setIsDefault(addressUpdateRequestDTO.getIsDefault());
                    address.setModified(new Date());
                    addressesRepository.save(address);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such address exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid address id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateAddressDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating address details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated user address").build();
    }

}
