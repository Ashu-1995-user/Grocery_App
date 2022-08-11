package com.grocery.response;

import com.grocery.entity.CartItem;
import com.grocery.entity.Orders;

public class OrderResponseDTO {
    private Integer code;
    private String message;
    private Orders order;
    private CartItem cartItem;
}
