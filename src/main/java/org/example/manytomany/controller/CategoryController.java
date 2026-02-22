package org.example.manytomany.controller;

import org.example.manytomany.entity.Category;
import org.example.manytomany.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    
    @PostMapping
    public Category AddCategory(@RequestBody Category category){
        return categoryService.Add(category);
    }
    @GetMapping
    public List<Category> getAllCategories(){
        return categoryService.findAll();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        categoryService.deleteById(id);
        return ResponseEntity.ok("Deleted Successfully..");
    }
    
    @GetMapping("/{id}")
    public Category getById(@PathVariable Long id){
        return categoryService.findById(id);
    }
    @PutMapping("/{id}")
    public Category updateById(@PathVariable Long id,@RequestBody Category category){
        return categoryService.updateById(id,category);
    }    
    
}
