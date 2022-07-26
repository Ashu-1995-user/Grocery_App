package com.grocery.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "categories")
public class Categories {
    @Id
    private String id;
    private String name;
    private String description;
    private String image;
    private String mobileImage;
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date created;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date modified;


}
