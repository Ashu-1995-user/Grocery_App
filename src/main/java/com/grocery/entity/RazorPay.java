package com.grocery.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RazorPay {
    private String razorPayOrderId;
    private String amount;
    private String receipt;
}
