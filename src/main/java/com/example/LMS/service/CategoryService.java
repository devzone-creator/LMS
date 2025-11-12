package com.example.LMS.service;

import com.example.LMS.entity.Category;
import com.example.LMS.repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    //Methods
    public List<Category> getAllCategories(){
        return categoryRepo.findAll();
    }

    public Category getCategoryByID(int id){
        return categoryRepo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public Category saveOrUpdate(Category category){
        return categoryRepo.save(category);
    }

    public void deleteCategoryById(int id){
        categoryRepo.findById(id).orElseThrow(() -> new RuntimeException("Do not Exist !!!"));

        categoryRepo.deleteById(id);
    }
}
