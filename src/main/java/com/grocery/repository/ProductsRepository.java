package com.grocery.repository;

import com.grocery.entity.Categories;
import com.grocery.entity.Products;
import com.grocery.entity.PromoCodes;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductsRepository extends MongoRepository<Products, String> {

    Optional<List<Products>> findByStatus(String status);

    Optional<Products> findByIdAndStatus(String id, String name);

    Optional<List<Products>> findBySubCategoryIdAndStatus(String subCategoryId, String name);

    Optional<List<Products>> findBySubCategoryId(String subCategoryId);
}
