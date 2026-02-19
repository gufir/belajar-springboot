package com.example.bookshelf.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder


public class BookResponse {
    private long id;
    private String title;
    private String author;
    private Integer publishedYear;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
