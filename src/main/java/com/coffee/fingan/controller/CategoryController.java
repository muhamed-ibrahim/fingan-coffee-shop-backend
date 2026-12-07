package com.coffee.fingan.controller;

import com.coffee.fingan.dto.response.CategoryRequest;
import com.coffee.fingan.service.CategoryService;
import com.coffee.fingan.shared.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<Object> listAllCategories(@RequestParam(value = "active",required = false) Boolean active, Pageable pageable) {
        return ApiResponse.success("categories retrivied successfully.",this.categoryService.getAll(active,pageable), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Object> createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
        return ApiResponse.success("category created successfully.",categoryService.createCategory(categoryRequest), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateCategory(@PathVariable(name = "id") Long id,@Valid @RequestBody CategoryRequest categoryRequest) {
        return ApiResponse.success("category updated successfully.",categoryService.updateCategory(id,categoryRequest), HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteCategory(@PathVariable(name = "id") Long id) {
        categoryService.deleteCategory(id);
        return ApiResponse.success("category deleted successfully.",null, HttpStatus.OK);
    }
}
