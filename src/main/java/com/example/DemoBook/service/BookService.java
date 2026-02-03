/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.DemoBook.service;

import com.example.DemoBook.model.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author TAN TAI
 */
@Service
public class BookService {

    private List<Book> books = new ArrayList<>();


//    // Tìm kiếm sách theo ID
//    public Book getBookById(int id) {
//        return books.stream()
//                    .filter(book -> book.getId() == id)
//                    .findFirst()
//                    .orElse(null);
//    }
//
//    // Thêm một quyển sách mới
//    public void addBook(Book book) {
//        books.add(book);
//    }
//
//    // Cập nhật thông tin sách dựa trên ID
//    public void updateBook(int id, Book updatedBook) {
//        books.stream()
//             .filter(book -> book.getId() == id)
//             .findFirst()
//             .ifPresent(book -> {
//                 book.setTitle(updatedBook.getTitle());
//                 book.setAuthor(updatedBook.getAuthor());
//             });
//    }
//
//    // Xóa sách khỏi danh sách theo ID
//    public void deleteBook(int id) {
//        books.removeIf(book -> book.getId() == id);
//    }
    
    
private int nextId = 1; // Dùng int trực tiếp, không cần (int) 1L

    // Lấy danh sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Thêm sách
    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    // 1. Tìm kiếm (Dùng int id)
    public Optional<Book> getBookById(int id) {
        return books.stream()
                    .filter(book -> book.getId() == id) // So sánh int trực tiếp
                    .findFirst();
    }

    // 2. Cập nhật (Book chứa int id sẵn rồi)
    public void updateBook(Book updatedBook) {
        books.stream()
             .filter(book -> book.getId() == updatedBook.getId())
             .findFirst()
             .ifPresent(book -> {
                 book.setTitle(updatedBook.getTitle());
                 book.setAuthor(updatedBook.getAuthor());
             });
    }

    // 3. Xóa sách (Dùng int id)
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}
