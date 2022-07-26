package com.grocery.repository;

import com.grocery.entity.Categories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface CategoriesRepository extends MongoRepository<Categories, String> {

    Optional<List<Categories>> findByStatus(String name);

    Optional<Categories> findByIdAndStatus(String categoryId, String name);
}
