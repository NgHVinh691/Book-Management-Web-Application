package com.hutech.bookstore.controllers;

import com.hutech.bookstore.models.Book;
import com.hutech.bookstore.services.BookService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.io.IOException;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public String showAllBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books/book-list"; // Đường dẫn đến file HTML
    }

    // Hiển thị Form thêm sách mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/add-book";
    }

    // Xử lý lưu sách mới vào Database
    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute("book") Book book, 
                        BindingResult result, 
                        @RequestParam("imageProduct") MultipartFile imageProduct) {
        if (result.hasErrors()) {
            return "books/add-book";
        }

        // Xử lý lưu file ảnh
        if (imageProduct != null && !imageProduct.isEmpty()) {
            try {
                // Lấy tên file gốc
                String fileName = imageProduct.getOriginalFilename();
                // Đường dẫn lưu file (nằm trong thư mục static/images của dự án)
                Path path = Paths.get("src/main/resources/static/images/" + fileName);
                // Copy file vào thư mục đó
                Files.copy(imageProduct.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                // Lưu tên file vào đối tượng Book
                book.setImage(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        bookService.addBook(book);
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBookById(id);
        return "redirect:/books";
    }

    // 1. Hiển thị Form sửa sách với dữ liệu cũ
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "books/edit-book";
    }

    // 2. Xử lý cập nhật dữ liệu
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             @RequestParam(value = "imageProduct", required = false) MultipartFile imageProduct) {
        if (result.hasErrors()) {
            return "books/edit-book";
        }
        book.setId(id);

        // Chỉ cập nhật ảnh khi user chọn file mới
        if (imageProduct != null && !imageProduct.isEmpty()) {
            try {
                String fileName = imageProduct.getOriginalFilename();
                Path path = Paths.get("src/main/resources/static/images/" + fileName);
                Files.copy(imageProduct.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                book.setImage(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        bookService.updateBook(book);
        return "redirect:/books";
    }
}