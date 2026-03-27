package com.backend.demo.dto;

import lombok.Data;

@Data
public class BookDto {
    private Long id;
    private String title;
    private String isbn;
    private Long authorId;
}