package com.adarsh.mongodb_playground.Repository;

import com.adarsh.mongodb_playground.Model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product,String> {

}
