package com.sad.coder.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fine_policy", indexes = {@Index(name = "idx_fine_category", columnList = "category")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class FinePolicy {

    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String category;

    @Builder.Default
    private double finePerDay = 100.0;
}
