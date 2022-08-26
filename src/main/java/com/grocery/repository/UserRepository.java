package com.grocery.repository;

import com.grocery.entity.Users;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<Users, String> {
    Users findByUserName(String userName);

    Users findByMobileNumber(String mobileNumber);

    Optional<Users> findByMobileNumberAndStatus(String mobile, String status);

    Optional<Users> findByIdAndStatus(String userId, String status);
}
