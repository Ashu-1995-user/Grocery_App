package com.grocery.repository;

import com.grocery.entity.PromoCodesHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromoCodesHistoryRepository extends MongoRepository<PromoCodesHistory, String> {

}
