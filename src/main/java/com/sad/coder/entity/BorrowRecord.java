package com.sad.coder.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "borrow_records", indexes = {
        @Index(name = "idx_borrowrec_borrower", columnList = "borrower_id"),
        @Index(name = "idx_borrowrec_book", columnList = "book_id"),
        @Index(name = "idx_borrowrec_due", columnList = "dueDate")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"book", "borrower"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class BorrowRecord {

    @Id
    @EqualsAndHashCode.Include
    @Column(length = 36, nullable = false, unique = true)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "borrower_id", nullable = false)
    private Borrower borrower;

    @Column(nullable = false)
    private LocalDate borrowDate;

    @Column(nullable = false)
    private LocalDate dueDate;

    private LocalDate returnDate;

    @Builder.Default
    private double fineAmount = 0.0;

    @Builder.Default
    private boolean active = true;
}
