package com.example.mongodbproject.repository;

import com.example.mongodbproject.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
