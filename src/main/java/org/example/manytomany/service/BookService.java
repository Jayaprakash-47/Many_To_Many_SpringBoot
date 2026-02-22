package org.example.manytomany.service;

import org.example.manytomany.entity.Book;
import org.example.manytomany.entity.Category;
import org.example.manytomany.repository.BookRepository;
import org.example.manytomany.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    public Book Add(Book book){
        List<Category> managedCategories = new ArrayList<>();
        for(Category category : book.getCategories()){
            if(category.getId() != null){
                managedCategories.add(categoryRepository.findById(category.getId()).orElse(category));
            } else if(category.getName() != null){
                Category existing = categoryRepository.findByName(category.getName()).orElse(null);
                if(existing != null){
                    managedCategories.add(existing);
                } else {
                    managedCategories.add(category);
                }
            }
        }
        book.setCategories(managedCategories);
        return bookRepository.save(book);
    }
    public List<Book> findAll(){
        return bookRepository.findAll();
    }
    public Book findById(Long id){
        return bookRepository.findById(id).orElse(null);
    }
    public boolean deleteById(Long id){
        if(id!=null){
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Book updateById(Long id,Book book){
        Book existing = bookRepository.findById(id).orElse(null);
        if(existing != null){
            existing.setTitle(book.getTitle());
            return bookRepository.save(existing);
        }
        return null;
    }
    
    public Book addCategoryToBook(Long bookId, Long categoryId){
        Book book = bookRepository.findById(bookId).orElse(null);
        Category category = categoryRepository.findById(categoryId).orElse(null);
        if(book != null && category != null){
            book.getCategories().add(category);
            return bookRepository.save(book);
        }
        return null;
    }
    
    public Book removeCategoryFromBook(Long bookId, Long categoryId){
        Book book = bookRepository.findById(bookId).orElse(null);
        if(book != null){
            book.getCategories().removeIf(c -> c.getId().equals(categoryId));
            return bookRepository.save(book);
        }
        return null;
    }
    
    public List<Book> findBooksByCategory(Long categoryId){
        return bookRepository.findByCategoriesId(categoryId);
    }

}
