package com.grocery.request;

import lombok.Data;

@Data
public class ProductRequestDTO {
    private String productId;
    private String name;
    private String description;
    private String categoryId;
    private String subCategoryId;
    private String brandId;
    private String image;
    private Double price;
    private String priceRange;
    private String ratePer;
    private Double totalStock;
    private Double alertStock;
    private String status;
}
