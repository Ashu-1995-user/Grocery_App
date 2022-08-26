package com.grocery.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Embedded;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "orders")
public class Orders {
    @Id
    private String id;
  //  @GeneratedValue(strategy = GenerationType.AUTO)


    @DBRef
    private Users user;
    @DBRef
    private Addresses address;
    @DBRef
    private PromoCodes promoCode;
    @DBRef
    private CartItem cartItems;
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
    private String status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date deliveryDate;

    private RazorPay razorPay;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date paymentDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date created;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    private Date modified;
}
