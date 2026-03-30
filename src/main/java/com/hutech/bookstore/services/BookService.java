package com.hutech.bookstore.services;

import com.hutech.bookstore.models.Book;
import com.hutech.bookstore.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    // Lấy tất cả danh sách sách
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Lưu sách mới hoặc cập nhật sách
    public void addBook(Book book) {
        bookRepository.save(book);
    }

    // Tìm sách theo ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
    }

    // Xóa sách
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    public void updateBook(Book book) {
        bookRepository.save(book);
    }
}