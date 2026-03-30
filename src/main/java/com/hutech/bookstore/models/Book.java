package com.hutech.bookstore.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*; // Import thư viện validation
import lombok.Data;

@Data
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 2, max = 100, message = "Tiêu đề phải từ 2 đến 100 ký tự")
    private String title;

    @NotBlank(message = "Tên tác giả không được để trống")
    private String author;

    @NotNull(message = "Giá không được để trống")
    @Min(value = 1, message = "Giá phải lớn hơn 0")
    private Double price;

    @NotBlank(message = "Thể loại không được để trống")
    private String category;

    @Column(name = "image")
    private String image;
}