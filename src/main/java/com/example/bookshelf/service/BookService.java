package com.example.bookshelf.service;

import java.util.List;

import com.example.bookshelf.dto.BookRequest;
import com.example.bookshelf.dto.BookResponse;

public interface BookService {
    BookResponse create(BookRequest request);
    List<BookResponse> findAll();
    BookResponse findById(Long id);
    BookResponse update(Long id, BookRequest request);
    void delete(Long id);
}
