package com.grocery.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.util.Date;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Document(collection = "addresses")
public class Addresses {
    @Id
    private String id;
    private String area;
    private String street;
    private String city;
    private String state;
    private String flatNo;
    private String buildingName;
    private String landmark;
    private String status;
    private Integer isDefault;
    private String pinCode;
    @ManyToOne
    @JoinColumn(name = "userId")
    @DBRef
    private Users user;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date created;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date modified;
}
