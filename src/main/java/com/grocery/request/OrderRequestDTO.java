package com.grocery.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
public class OrderRequestDTO {
    private String userId;
    private String addressId;
    private String promoId;
    private String deliveryType;
    private String deliveryOption;
    private String code;
    private float deliveryCharges;
    private float packingCharges;
    private float taxAmount;
    private float totalPrice;
    private float offerPrice;
    private float promoCharges;
    private float orderPrice;
    private String paymentMethod;
    private String specialInstruction;
    private Date paymentDate;

}
