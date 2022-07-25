package com.grocery.request;

import lombok.Data;

@Data
public class AddressUpdateRequestDTO {

    private String addressId;
    private String area;
    private String street;
    private String city;
    private String state;
    private String flatNo;
    private String buildingName;
    private String landmark;
    private Integer isDefault;
}
