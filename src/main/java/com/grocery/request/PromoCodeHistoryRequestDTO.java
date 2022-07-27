package com.grocery.request;

import lombok.Data;

@Data
public class PromoCodeHistoryRequestDTO {

    String promoCodeId;
    String orderId;
    String userId;
}
