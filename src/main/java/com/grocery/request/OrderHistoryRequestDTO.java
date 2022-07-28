package com.grocery.request;

import lombok.Data;

@Data
public class OrderHistoryRequestDTO {
    String orderId;
    String orderStatus;
}
