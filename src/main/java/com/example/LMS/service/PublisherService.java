package com.example.LMS.service;

import com.example.LMS.entity.Publisher;
import com.example.LMS.repo.PublisherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {

    @Autowired
    private PublisherRepo publisherRepo;

    public List<Publisher> getAllPublishers(){
        return publisherRepo.findAll();
    }

    public Publisher getPublisherById(int id){
        return publisherRepo.findById(id).orElseThrow(() -> new RuntimeException("Publisher do not exist"));
    }

    public Publisher saveOrUpdate(Publisher publisher){
        return publisherRepo.save(publisher);
    }

    public void deletePublisherById(int id){
        publisherRepo.findById(id).orElseThrow(() -> new RuntimeException("Do not exist"));

        publisherRepo.deleteById(id);
    }

}