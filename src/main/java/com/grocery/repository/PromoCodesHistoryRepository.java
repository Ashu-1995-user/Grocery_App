package com.grocery.repository;

import com.grocery.entity.PromoCodesHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PromoCodesHistoryRepository extends MongoRepository<PromoCodesHistory, String> {

    Optional<List<PromoCodesHistory>> findByUserId(String id);

}
