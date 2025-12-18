package com.example.bookstore.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BookRequest {

    private String title;
    private String author;
    private String genre;
    private String isbn;
    private BigDecimal price;
    private Integer stock;
    private String description;
    private String imageUrl;
}
