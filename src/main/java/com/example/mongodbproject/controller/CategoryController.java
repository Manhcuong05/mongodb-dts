package com.example.mongodbproject.controller;

import com.example.mongodbproject.entity.Category;
import com.example.mongodbproject.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryRepository categories;

    @GetMapping
    public List<Category> all() { return categories.findAll(); }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody Category c) {
        return ResponseEntity.ok(categories.save(c));
    }
}
