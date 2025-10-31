package com.sad.coder.repository;

import com.sad.coder.entity.Book;
import com.sad.coder.repository.projection.BookAvailabilitySummaryProjection;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID>, JpaSpecificationExecutor<Book> {

    Optional<Book> findByTitleAndAuthorAndDeletedFalse(String title, String author);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT b
        FROM Book b
        WHERE b.id = :id
          AND b.deleted = false
        """)
    Optional<Book> findByIdForUpdate(@Param("id") UUID id);

    List<Book> findByCategoryAndDeletedFalse(String category);

    @Query("""
        SELECT b FROM Book b
        WHERE (b.category = :category OR b.author = :author)
        AND b.id <> :bookId
        """)
    List<Book> findSimilarBooks(@Param("bookId") UUID bookId,
                                @Param("category") String category,
                                @Param("author") String author);

    @Query("""
        SELECT b.category as category,
               SUM(CASE WHEN b.isAvailable = true THEN b.availableCopies ELSE 0 END) as available,
               SUM(b.totalCopies) as total
        FROM Book b
        GROUP BY b.category
        """)
    List<BookAvailabilitySummaryProjection> getAvailabilitySummary();
}
