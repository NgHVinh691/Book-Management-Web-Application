package com.hutech.bookstore.repositories;

import com.hutech.bookstore.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Không cần viết code, JpaRepository đã có sẵn save(), findAll(), delete()...
}