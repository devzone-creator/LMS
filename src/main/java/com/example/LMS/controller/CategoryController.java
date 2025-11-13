package com.example.LMS.controller;

import com.example.LMS.entity.Category;
import com.example.LMS.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    //This is an instance of auto service
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(){
        List<Category> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable int id){
        Category category = categoryService.getCategoryByID(id);
        if(category == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    @PostMapping
    public ResponseEntity<Category> saveCategory(@RequestBody Category category){
        Category createdCategory = categoryService.saveOrUpdate(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateAuthor(@PathVariable int id, @RequestBody Category category){
        Category existingCategory = categoryService.getCategoryByID(id);
        if(existingCategory == null){
            return ResponseEntity.notFound().build();
        }
        category.setId(id); //Ensure the id is set correctly
        categoryService.saveOrUpdate(category);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeAuthor(@PathVariable int id){
        Category category = categoryService.getCategoryByID(id);
        if(category == null){
            return ResponseEntity.notFound().build();
        }
        categoryService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }

}