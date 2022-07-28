package com.grocery.repository;

import com.grocery.entity.SubCategories;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubCategoryRepository extends MongoRepository<SubCategories, String> {


    Optional<SubCategories> findByIdAndStatus(String subCategoryId, String status);

    Optional<List<SubCategories>> findByCategoryIdAndStatus(String categoryId, String status);
}
