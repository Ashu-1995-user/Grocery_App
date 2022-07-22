package com.grocery.repository;

import com.grocery.entity.Addresses;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressesRepository extends MongoRepository<Addresses, String> {

    Optional<List<Addresses>> findByUsersIdAndStatus(String userId, String status);

    Optional<Addresses> findByIdAndStatus(String addressId, String status);
}
