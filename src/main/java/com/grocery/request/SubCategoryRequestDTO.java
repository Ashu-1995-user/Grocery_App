package com.grocery.request;

import lombok.Data;

@Data
public class SubCategoryRequestDTO {
    private String name;
    private String description;
    private String categoryId;
    private String status;

}
