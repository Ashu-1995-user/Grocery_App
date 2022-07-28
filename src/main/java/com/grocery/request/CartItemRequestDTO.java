package com.grocery.request;

import lombok.Data;
@Data
public class CartItemRequestDTO {
    private int quantity;
    private String userId;
    private String productId;
}
