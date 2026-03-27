package com.backend.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // 1 Author punya banyak Book
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Book> books;
}