package com.samina.blog.controllers;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.samina.blog.payloads.CategoryDto;
import com.samina.blog.services.CategoryService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // CREATE
    @PostMapping("/")
    public ResponseEntity<CategoryDto> create(@Valid @RequestBody CategoryDto dto) {
        return new ResponseEntity<>(categoryService.createCategory(dto), HttpStatus.CREATED);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<CategoryDto> update(@Valid @RequestBody CategoryDto dto,
                                              @PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.updateCategory(dto, id));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok(Map.of("message", "Category deleted"));
    }

    // GET ONE
    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> get(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.getCategory(id));
    }

    // GET ALL
    @GetMapping("/")
    public ResponseEntity<List<CategoryDto>> getAll() {
        return ResponseEntity.ok(categoryService.getCategories());
    }
}