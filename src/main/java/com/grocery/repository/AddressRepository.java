package com.grocery.repository;

import com.grocery.entity.Addresses;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface AddressRepository extends MongoRepository<Addresses, String> {
}
