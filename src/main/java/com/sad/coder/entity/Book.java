package com.sad.coder.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "books",
        indexes = {
                @Index(name = "idx_books_title", columnList = "title"),
                @Index(name = "idx_books_author", columnList = "author"),
                @Index(name = "idx_books_category", columnList = "category")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "borrowRecords")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Book {

    @Id
    @EqualsAndHashCode.Include
    @Column(length = 36, nullable = false, unique = true)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    @Column(nullable = false)
    private String title;

    private String author;

    private String category;

    /**
     * explicit flag; can be derived from availableCopies > 0
     */
    @Builder.Default
    private boolean isAvailable = true;

    @Builder.Default
    private int totalCopies = 0;

    @Builder.Default
    private int availableCopies = 0;

    @Builder.Default
    private boolean deleted = false;

    @Version
    private Long version;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = false)
    @Builder.Default
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
}
