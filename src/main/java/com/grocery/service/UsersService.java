package com.grocery.service;

import com.grocery.entity.Addresses;
import com.grocery.entity.Users;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.AddressesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    public CommonResponseDTO newUserSignUp(UserSignUpRequestDTO userSignUpRequestDTO) {
        if (userSignUpRequestDTO.getMobileNumber() != null && userSignUpRequestDTO.getMobileNumber().length() < 10) {
           throw new AppException("Please check your mobile number", HttpStatus.BAD_REQUEST);
        }

        if(userSignUpRequestDTO.getEmail() != null && !userSignUpRequestDTO.getEmail().matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")) {
           throw new AppException("Please check your email", HttpStatus.BAD_REQUEST);
        }
        if(!userSignUpRequestDTO.getPassword().matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&])[A-Za-z\\d@$!%*#?&]{8,}$") && userSignUpRequestDTO.getPassword()!=null && userSignUpRequestDTO.getPassword().length()<8) {
           throw new AppException("Please check your password that matches Minimum eight characters, at least one letter, one number and one special character", HttpStatus.BAD_REQUEST);
        }
        if(!userSignUpRequestDTO.getPassword().equalsIgnoreCase(userSignUpRequestDTO.getConfirmPassword()))
        {
            throw new AppException("Password do not match Please enter correctly", HttpStatus.BAD_REQUEST);
        }
        Optional<Users> user = Optional.ofNullable(userRepository.findByMobileNumber(userSignUpRequestDTO.getMobileNumber()));
        if(!user.isPresent()) {
            Users users = Users.builder()
                    .firstName(userSignUpRequestDTO.getFirstName())
                    .lastName(userSignUpRequestDTO.getLastName())
                    .userName(userSignUpRequestDTO.getEmail())
                    .email(userSignUpRequestDTO.getEmail())
                    .mobileNumber(userSignUpRequestDTO.getMobileNumber())
                    .password(userSignUpRequestDTO.getPassword())
                    .confirmPassword(userSignUpRequestDTO.getConfirmPassword())
                    .gender(userSignUpRequestDTO.getGender())
                    .avatar(userSignUpRequestDTO.getAvatar())
                    .isVerified(0)
                    .enableNotification(0)
                    .deviceToken(userSignUpRequestDTO.getDeviceToken())
                    .deviceType(userSignUpRequestDTO.getDeviceType())
                    .socialId(userSignUpRequestDTO.getSocialId())
                    .role(userSignUpRequestDTO.getRole())
                    .status((userSignUpRequestDTO.getStatus()==null) ? Status.ACTIVE.name(): userSignUpRequestDTO.getStatus())
                    .created(new Date())
                    .modified(new Date())
                    .build();
            userRepository.save(users);
        }else
            throw new AppException("User Is Already Present", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully added new user").build();
    }

    public CommonResponseDTO getUserDetails(String mobile) {
            Optional<Users> users = userRepository.findByMobileNumberAndStatus(mobile, Status.ACTIVE.name());
            if (users.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned user details")
                        .data(users.get())
                        .build();
            else
                throw new AppException("No such active User exist", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO updateUserDetails(UserUpdateRequestDTO userUpdateRequestDTO){
            if (userUpdateRequestDTO.getUserId() != null && userUpdateRequestDTO.getUserId() != "") {
                Optional<Users> userOptional = userRepository.findByIdAndStatus(userUpdateRequestDTO.getUserId(), Status.ACTIVE.name());
                if (userOptional.isPresent()) {
                    Users users = userOptional.get();
                    users.setFirstName(userUpdateRequestDTO.getFirstName());
                    users.setLastName(userUpdateRequestDTO.getLastName());
                    users.setPassword(userUpdateRequestDTO.getPassword());
                    users.setConfirmPassword(userUpdateRequestDTO.getConfirmPassword());
                    users.setAvatar(userUpdateRequestDTO.getAvatar());
                    users.setStatus((userUpdateRequestDTO.getStatus()==null) ? users.getStatus(): userUpdateRequestDTO.getStatus());
                    users.setGender(userUpdateRequestDTO.getGender());
                    users.setSocialId(userUpdateRequestDTO.getSocialId());
                    users.setModified(new Date());
                    userRepository.save(users);
                } else
                    throw new AppException("No such active user exist", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid user Id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully updated user profile").build();
    }

    public CommonResponseDTO getActiveAddresses(String userId) {
        if("".equalsIgnoreCase(userId) || userId!=null) {
            Optional<List<Addresses>> addressList = addressesRepository.findByUserIdAndStatus(userId, Status.ACTIVE.name());
            if (addressList.isPresent() && !addressList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned address list")
                        .data(addressList.get())
                        .build();
            else
                throw new AppException("No address submitted for user", HttpStatus.BAD_REQUEST);
        }
            throw new AppException("Error while fetching addresses", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO updateAddressDetails(AddressUpdateRequestDTO addressUpdateRequestDTO) {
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
                    throw new AppException("No such active Address exist", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid Address Id", HttpStatus.BAD_REQUEST);

            return CommonResponseDTO.builder().code(200).message("Successfully updated user address Details").build();
  }
    public CommonResponseDTO deleteUserDetails(String id){
            Optional<Users> userOptional = userRepository.findById(id);
            if (userOptional.isPresent()) {
                userRepository.deleteById(id);
            } else
                throw new AppException("User is not available for that Id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("User Deleted Successfully").build();
    }

    public CommonResponseDTO newAddressDetails(AddressRequestDTO addressDTO){
        if (addressDTO.getPinCode() != null && !addressDTO.getPinCode().matches("^[1-9]{1}[0-9]{2}\\s{0,1}[0-9]{3}$")) {
            throw new AppException("Please Enter valid PinCode", HttpStatus.BAD_REQUEST);
        }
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
            } else
                throw new AppException("User is not Present", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully added new Address").build();
    }


    public CommonResponseDTO deleteAddressDetails(String id) {
            Optional<Addresses> addressOptional = addressesRepository.findById(id);
            if (addressOptional.isPresent()) {
                addressesRepository.deleteById(id);
            } else
                throw new AppException("Address is not available for that id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Address Deleted Successfully").build();

    }

    public CommonResponseDTO updateUserStatusDetails(StatusUpdateRequestDTO statusUpdateRequestDTO) {
            if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
                Optional<Users> userOptional = userRepository.findById(statusUpdateRequestDTO.getId());
                if (userOptional.isPresent()) {
                    Users users = userOptional.get();
                    users.setStatus(statusUpdateRequestDTO.getStatus());
                    users.setModified(new Date());
                    userRepository.save(users);
                } else
                    throw new AppException("User is not available for that id", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid User id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("User status updated Successfully").build();

    }

    public CommonResponseDTO updateAddressStatusDetails(StatusUpdateRequestDTO statusUpdateRequestDTO) {
            if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
                Optional<Addresses> AddressOptional = addressesRepository.findById(statusUpdateRequestDTO.getId());
                if (AddressOptional.isPresent()) {
                    Addresses address = AddressOptional.get();
                    address.setStatus(statusUpdateRequestDTO.getStatus());
                    address.setModified(new Date());
                    addressesRepository.save(address);
                } else
                    throw new AppException("Address is not available for that id", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid Address id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Address status updated Successfully").build();

    }
    public CommonResponseDTO getAllDetails(){

            Optional<List<Users>> user = Optional.of(userRepository.findAll());
            if (user.isPresent() )
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully Fetch User list ")
                        .data(user.get())
                        .build();
            else
                throw new AppException("No User submitted", HttpStatus.BAD_REQUEST);
    }
}
