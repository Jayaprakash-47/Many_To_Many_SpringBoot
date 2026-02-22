package org.example.manytomany.controller;

import org.example.manytomany.entity.Book;
import org.example.manytomany.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping
    public Book AddBook(@RequestBody Book book){
        return bookService.Add(book);
    }
    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        bookService.deleteById(id);
        return ResponseEntity.ok("Deleted Successfully..");
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id){
        return bookService.findById(id);
    }
    @PutMapping("/{id}")
    public Book updateById(@PathVariable Long id,@RequestBody Book book){
        return bookService.updateById(id,book);
    }
    
    @PostMapping("/{bookId}/categories/{categoryId}")
    public Book addCategoryToBook(@PathVariable Long bookId, @PathVariable Long categoryId){
        return bookService.addCategoryToBook(bookId, categoryId);
    }
    
    @DeleteMapping("/{bookId}/categories/{categoryId}")
    public Book removeCategoryFromBook(@PathVariable Long bookId, @PathVariable Long categoryId){
        return bookService.removeCategoryFromBook(bookId, categoryId);
    }
    
    @GetMapping("/category/{categoryId}")
    public List<Book> getBooksByCategory(@PathVariable Long categoryId){
        return bookService.findBooksByCategory(categoryId);
    }
}
