package com.example.mongodbproject.repository;

import com.example.mongodbproject.entity.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoryRepository extends MongoRepository<Category, String> {
}
