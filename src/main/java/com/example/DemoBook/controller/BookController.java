/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.DemoBook.controller;

import org.springframework.ui.Model;
import com.example.DemoBook.model.Book;
import com.example.DemoBook.service.BookService;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author TAN TAI
 */
@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

//    // 1. Lấy danh sách tất cả sách
//    @GetMapping
//    public List<Book> getAllBooks() {
//        return bookService.getAllBooks();
//    }
//
//    // 2. Lấy thông tin sách theo ID
//    @GetMapping("/{id}")
//    public Book getBookById(@PathVariable int id) {
//        return bookService.getBookById(id);
//    }
//
//    // 3. Thêm sách mới
//    @PostMapping
//    public String addBook(@RequestBody Book book) {
//        bookService.addBook(book);
//        return "Book added successfully!";
//    }
//
//    // 4. Cập nhật thông tin sách
//    @PutMapping("/{id}")
//    public String updateBook(@PathVariable int id, @RequestBody Book updatedBook) {
//        bookService.updateBook(id, updatedBook);
//        return "Book updated successfully!";
//    }
//
//    // 5. Xóa sách theo ID
//    @DeleteMapping("/{id}")
//    public String deleteBook(@PathVariable int id) {
//        bookService.deleteBook(id);
//        return "Book deleted successfully!";
//    }
//    @GetMapping("/books")
//    public List<Book> getBooks() {
//        return Arrays.asList(new Book(2025,"J2EE","Huy Cuong"));
//    }
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books";
    }

    // Sửa Long -> int
    @GetMapping("/edit/{id}")
    public String editBookForm(@PathVariable int id, Model model) {
        bookService.getBookById(id).ifPresent(book -> model.addAttribute("book", book));
        return "edit-book";
    }

    @PostMapping("/edit")
    public String updateBook(@ModelAttribute Book book) {
        bookService.updateBook(book);
        return "redirect:/books";
    }

    // Sửa Long -> int
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
