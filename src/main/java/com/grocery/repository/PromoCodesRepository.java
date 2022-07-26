package com.grocery.repository;

import com.grocery.entity.PromoCodes;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PromoCodesRepository extends MongoRepository<PromoCodes, String> {

    Optional<List<PromoCodes>> findByStatus(String status);
    Optional<PromoCodes> findByIdAndStatus(String id,String status);
}
