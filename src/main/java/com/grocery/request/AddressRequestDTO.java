package com.grocery.request;

import com.grocery.entity.Users;
import com.grocery.enums.Status;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.DBRef;
@Data
public class AddressRequestDTO {
    private String area;
    private String street;
    private String city;
    private String state;
    private String flatNo;
    private String buildingName;
    private String landmark;
    private String pinCode;

    private String userId;

}
