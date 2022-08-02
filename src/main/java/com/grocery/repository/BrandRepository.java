package com.grocery.repository;

import com.grocery.entity.Brands;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface BrandRepository extends MongoRepository<Brands,String> {

    Optional<List<Brands>> findByCategoryIdAndStatus(String categoryId, String status);

    Optional<Brands> findByIdAndStatus(String brandId, String status);
}
