package com.grocery.request;

import lombok.*;

import java.util.Date;

@Data
public class PromoCodeRequestDTO {
    private String promoCodeId;
    private String name;
    private String code;
    private String description;
    private Date validFrom;
    private Date validTo;
    private String type;
    private Double discountValue;
    private Integer maxNoOfUse;
    private String image;
    private String mobileImage;
    private Double minOrderAmount;
    private Double maxOrderAmount;
}
