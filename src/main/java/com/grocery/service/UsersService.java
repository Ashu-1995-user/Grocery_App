package com.grocery.service;

import com.grocery.entity.Addresses;
import com.grocery.entity.Users;
import com.grocery.enums.Status;
import com.grocery.repository.AddressesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UsersService {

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

    public CommonResponseDTO getUserDetails(String mobile) throws Exception {
        try {
            Optional<Users> users = userRepository.findByMobileNumberAndStatus(mobile, Status.ACTIVE.name());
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
            Optional<List<Addresses>> addressList = addressesRepository.findByUserIdAndStatus(userId, Status.ACTIVE.name());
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
                    return CommonResponseDTO.builder().code(500).message("No such active address exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid address id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateAddressDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating address details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated user address").build();
    }

    public CommonResponseDTO deleteUserDetails(String id) throws Exception {
        try {
            Optional<Users> userOptional = userRepository.findById(id);
            if (userOptional.isPresent()) {
                userRepository.deleteById(id);
            } else
                return CommonResponseDTO.builder().code(500).message("User is not available for that id").build();

        } catch (Exception exception) {
            System.err.println("Exception in DeleteUser() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Deleting the user").build();
        }
        return CommonResponseDTO.builder().code(200).message("User Deleted Successfully").build();

    }

    public CommonResponseDTO newAddressDetails(AddressRequestDTO addressDTO) throws Exception {
        try {

            Optional<Users> usersOptional = userRepository.findById(addressDTO.getUserId());
            if (usersOptional.isPresent()) {
                Addresses address = Addresses.builder()
                        .area(addressDTO.getArea())
                        .street(addressDTO.getStreet())
                        .city(addressDTO.getCity())
                        .state(addressDTO.getState())
                        .flatNo(addressDTO.getFlatNo())
                        .buildingName(addressDTO.getBuildingName())
                        .landmark(addressDTO.getLandmark())
                        .pinCode(addressDTO.getPinCode())
                        .status(Status.ACTIVE.name())
                        .user(usersOptional.get())
                        .isDefault(0)
                        .created(new Date())
                        .modified(new Date()).build();
                addressesRepository.save(address);
            } else {
                return CommonResponseDTO.builder().code(500).message("Invalid user id").build();
            }
        } catch (Exception exception) {
            System.err.println("Exception in newAddressDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new Address").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new Address").build();
    }


    public CommonResponseDTO deleteAddressDetails(String id) {
        try {

            Optional<Addresses> addressOptional = addressesRepository.findById(id);
            if (addressOptional.isPresent()) {
                addressesRepository.deleteById(id);
            } else
                return CommonResponseDTO.builder().code(500).message("Address is not available for that id").build();
        } catch (Exception exception) {
            System.err.println("Exception in deleteAddressDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Deleting the Address").build();
        }
        return CommonResponseDTO.builder().code(200).message("Address Deleted Successfully").build();

    }

    public CommonResponseDTO updateUserStatusDetails(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        try {
            if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
                Optional<Users> userOptional = userRepository.findById(statusUpdateRequestDTO.getId());
                if (userOptional.isPresent()) {
                    Users users = userOptional.get();
                    users.setStatus(statusUpdateRequestDTO.getStatus());
                    users.setModified(new Date());
                    userRepository.save(users);
                } else
                    return CommonResponseDTO.builder().code(500).message("User is not available for that id").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid User id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateUserStatusDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Updating status of the user").build();
        }
        return CommonResponseDTO.builder().code(200).message("User status updated Successfully").build();

    }

    public CommonResponseDTO updateAddressStatusDetails(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        try {
            if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
                Optional<Addresses> AddressOptional = addressesRepository.findById(statusUpdateRequestDTO.getId());
                if (AddressOptional.isPresent()) {
                    Addresses address = AddressOptional.get();
                    address.setStatus(statusUpdateRequestDTO.getStatus());
                    address.setModified(new Date());
                    addressesRepository.save(address);
                } else
                    return CommonResponseDTO.builder().code(500).message("Address is not available for that id").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid Address id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateAddressStatusDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Updating status of the Address").build();
        }
        return CommonResponseDTO.builder().code(200).message("Address status updated Successfully").build();

    }
    public CommonResponseDTO getAllDetails() throws Exception {
        try {
            Optional<List<Users>> user = Optional.of(userRepository.findAll());
            if (user.isPresent() )
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully Fetch User list ")
                        .data(user.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No User submitted ")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getAllDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching User Details").build();
        }
    }
}
