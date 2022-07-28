package com.grocery.request;

import lombok.Data;

@Data
public class CartItemUpdateDTO {
    private String cartId;
    private int quantity;
    private String productId;
}
