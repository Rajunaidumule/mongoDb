package com.td.mongodb.controller;

import com.td.mongodb.model.Employee;
import com.td.mongodb.repo.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
    @Autowired
    BookRepository repository;

    @PostMapping("/saveBook")
    public String saveBook(@RequestBody Employee employee) {
        repository.save(employee);
        return "EMployee saved successfully";
    }
}
