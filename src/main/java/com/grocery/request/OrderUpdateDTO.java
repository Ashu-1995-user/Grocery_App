package com.grocery.request;

import lombok.Data;
import java.util.Date;

@Data
public class OrderUpdateDTO {
    private String orderId;
    private String addressId;
    private String promoId;
    private String cartItemId;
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
    private String status;
    private String RazorPayOrderId;
    private String RazorPayReceipt;
    private Date deliveryDate;

}
