package com.grocery.request;

import lombok.Data;

@Data
public class CategoryRequestDTO {

    private String name;
    private String description;
    private String image;
    private String mobileImage;
    private String status;

}
