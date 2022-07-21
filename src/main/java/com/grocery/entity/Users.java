package com.grocery.entity;

import com.grocery.enums.Gender;
import com.grocery.enums.Role;
import com.grocery.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "users")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String otp;
    private String mobileNumber;
    private Gender gender;
    private String avatar;
    private Integer isVerified;
    private Integer enableNotification;
    private String deviceToken;
    private String deviceType;
    private DateTime lastLogin;
    private String socialId;
    private Role role;
    private Status status;
    private DateTime created;
    private DateTime modified;
}
