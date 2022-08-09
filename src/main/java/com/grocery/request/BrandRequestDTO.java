package com.grocery.request;

import lombok.Data;

@Data
public class BrandRequestDTO {
    private String categoryId;
    private String name;
    private String description;
    private String status;

}
