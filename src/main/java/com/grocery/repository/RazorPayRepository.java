package com.grocery.repository;

import com.grocery.entity.RazorPay;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RazorPayRepository extends MongoRepository<RazorPay,String> {
}
