package com.grocery.request;

import lombok.Data;
@Data
public class CategoryUpdateDTO {
        private String categoryId;
        private String name;
        private String description;
        private String image;
        private String mobileImage;
        private String status;



}
