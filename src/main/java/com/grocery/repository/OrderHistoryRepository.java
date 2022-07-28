package com.grocery.repository;


import com.grocery.entity.OrderHistory;
import com.grocery.entity.Orders;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface OrderHistoryRepository extends MongoRepository<OrderHistory, String> {

    Optional<List<OrderHistory>> findByOrderUserId(String id);
}
