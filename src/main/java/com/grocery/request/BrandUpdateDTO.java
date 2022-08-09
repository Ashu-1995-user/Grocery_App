package com.grocery.request;

import lombok.Data;

@Data
public class BrandUpdateDTO {
    private String brandId;
    private String name;
    private String description;
    private String status;

}
