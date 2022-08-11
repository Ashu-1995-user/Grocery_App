package com.grocery.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Entity;
import javax.persistence.Id;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Document(collection = "RazorPayDetails")
public class RazorPay {
    @Id
    private String id;

    private String amount;
    private String receipt;
    private String currency;

}
