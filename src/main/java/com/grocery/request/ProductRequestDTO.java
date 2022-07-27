package com.grocery.request;

import lombok.Data;

@Data
public class ProductRequestDTO {
    private String productId;
    private String name;
    private String description;
    private String category;
    private String subCategory;
    private String brandId;
    private String image;
    private Double price;
    private String priceRange;
    private String ratePer;
    private Double totalStock;
    private Double alertStock;
}
