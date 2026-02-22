package org.example.manytomany.service;

import org.example.manytomany.entity.Category;
import org.example.manytomany.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    
    public Category Add(Category category){
        return categoryRepository.save(category);
    }
    public List<Category> findAll(){
        return categoryRepository.findAll();
    }
    public Category findById(Long id){
        return categoryRepository.findById(id).orElse(null);
    }
    public boolean deleteById(Long id){
        if(id!=null){
            categoryRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public Category updateById(Long id,Category category){
        Category existing = categoryRepository.findById(id).orElse(null);
        if(existing != null){
            existing.setName(category.getName());
            return categoryRepository.save(existing);
        }
        return null;
    }
}
