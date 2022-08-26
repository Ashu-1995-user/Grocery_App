package com.grocery.repository;

import com.grocery.entity.Orders;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends MongoRepository<Orders,String> {

    Optional<List<Orders>> findByUserId(String id);

    Optional<List<Orders>> findByRazorPay();
}

