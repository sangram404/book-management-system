package com.sad.coder.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "borrowers", indexes = {@Index(name = "idx_borrower_email", columnList = "email")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "borrowRecords")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Borrower {

    @Id
    @EqualsAndHashCode.Include
    @Column(length = 36, nullable = false, unique = true)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private MembershipType membershipType = MembershipType.BASIC;

    @Builder.Default
    private int maxBorrowLimit = 2;

    @OneToMany(mappedBy = "borrower", cascade = CascadeType.ALL, orphanRemoval = false)
    @Builder.Default
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    public enum MembershipType {
        BASIC, PREMIUM
    }
}
