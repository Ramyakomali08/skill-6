package com.example.SpringMVCWeb.controller;

import com.example.SpringMVCWeb.model.Book;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {
    List<Book> bookList = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}