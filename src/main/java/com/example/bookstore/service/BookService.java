package com.example.bookstore.service;

import com.example.bookstore.dto.BookRequest;
import com.example.bookstore.dto.BookResponse;
import org.springframework.data.domain.Page;

public interface BookService {

    BookResponse createBook(BookRequest request);

    Page<BookResponse> getAllBooks(int page, int size, String sortBy);

    BookResponse getBookById(Long id);

    BookResponse updateBook(Long id, BookRequest request);

    void deleteBook(Long id);
}
