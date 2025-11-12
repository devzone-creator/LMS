package com.example.LMS.service;

import com.example.LMS.entity.Book;
import com.example.LMS.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    public List<Book> getAllBooks(){
        return bookRepo.findAll();
    }

    public Book getBookById(int id){
        return bookRepo.findById(id).orElseThrow(() -> new RuntimeException("Book do not exist"));
    }

    public Book saveOrUpdate(Book book){
        return bookRepo.save(book);
    }

    public void deleteBookById(int id){
        bookRepo.findById(id).orElseThrow(() -> new RuntimeException("Do not exist"));

        bookRepo.deleteById(id);
    }
}