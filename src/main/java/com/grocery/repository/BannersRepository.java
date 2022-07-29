package com.grocery.repository;

import com.grocery.entity.Banners;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BannersRepository extends MongoRepository<Banners, String> {

}
