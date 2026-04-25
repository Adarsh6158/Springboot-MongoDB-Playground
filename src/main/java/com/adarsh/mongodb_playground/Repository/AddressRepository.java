package com.adarsh.mongodb_playground.Repository;

import com.adarsh.mongodb_playground.Model.Address;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends MongoRepository<Address,String> {

}
