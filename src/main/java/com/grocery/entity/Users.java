package com.grocery.entity;

import com.grocery.enums.Gender;
import com.grocery.enums.Role;
import com.grocery.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Document(collection = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String otp;
    private String mobileNumber;
    private String gender;
    private String avatar;
    private int isVerified;
    private int enableNotification;
    private String deviceToken;
    private String deviceType;
    private DateTime lastLogin;
    private String socialId;
    private String role;
    private String status;
    private DateTime created;
    private DateTime modified;

}
