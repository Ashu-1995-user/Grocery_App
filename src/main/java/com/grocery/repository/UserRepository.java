package com.grocery.repository;

import com.grocery.entity.Users;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<Users, String> {
    Users findByUserName(String userName);

    Users findByMobileNumber(String userName);
}
