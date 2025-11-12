package com.example.LMS.service;

import com.example.LMS.entity.Author;
import com.example.LMS.repo.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepo authorRepo;

    //We need method and first is to get list of all authors
    public List<Author> getAllAuthors(){
        return authorRepo.findAll();
    }

    //Then we need to get an author by id
    public Author getAuthorById(int id){
        return authorRepo.findById(id).orElseThrow(() -> new RuntimeException("Id not found !!"));
    }

    public Author saveOrUpdateAuthor(Author author){
        return authorRepo.save(author);
    }

    public void deleteAuthorById(int id){
        authorRepo.findById(id).orElseThrow(() -> new RuntimeException("Do not exist !!!"));

        authorRepo.deleteById(id);
    }

}