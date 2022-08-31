package com.grocery.repository;

import com.grocery.entity.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends MongoRepository<CartItem,String> {

    Optional<List<CartItem>> findByUserId(String userId);

    Optional<CartItem> findByUserIdAndProductId(String userId, String product);

}
