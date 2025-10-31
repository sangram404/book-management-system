package com.sad.coder.repository;


import com.sad.coder.entity.BorrowRecord;
import com.sad.coder.repository.projection.BorrowerActivityProjection;
import com.sad.coder.repository.projection.TopBorrowedProjection;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, UUID> {

    @Query("select br from BorrowRecord br where br.borrower.id = :borrowerId order by br.borrowDate desc")
    List<BorrowRecord> findByBorrowerId(@Param("borrowerId") UUID borrowerId);

    @Query("select br from BorrowRecord br where br.returnDate is null")
    List<BorrowRecord> findActiveRecords();

    @Query("select br from BorrowRecord br where br.borrower.id = :borrowerId and br.book.id = :bookId and br.returnDate is null")
    Optional<BorrowRecord> findActiveByBorrowerAndBook(@Param("borrowerId") UUID borrowerId, @Param("bookId") UUID bookId);

    @Query("select br from BorrowRecord br where br.returnDate is null and br.dueDate < :today")
    List<BorrowRecord> findOverdue(@Param("today") LocalDate today);

    long countByBorrowerIdAndReturnDateIsNull(UUID borrowerId);

    @Query("select br.book.id as bookId, br.book.title as title, count(br) as borrowCount " +
            "from BorrowRecord br group by br.book.id, br.book.title order by borrowCount desc")
    List<TopBorrowedProjection> findTopBorrowedBooks(Pageable pageable);

    @Query("select br.borrower.id as borrowerId, br.borrower.name as name, " +
            "count(br) as totalBorrowed, " +
            "sum(case when br.returnDate is null and br.dueDate < :today then 1 else 0 end) as overdueCount, " +
            "sum(br.fineAmount) as totalFines " +
            "from BorrowRecord br " +
            "group by br.borrower.id, br.borrower.name")
    List<BorrowerActivityProjection> findBorrowerActivity(@Param("today") LocalDate today);

    @Query("select case when count(br) > 0 then true else false end from BorrowRecord br where br.book.id = :bookId and br.returnDate is null")
    boolean existsByBookIdAndReturnDateIsNull(@Param("bookId") java.util.UUID bookId);

    boolean existsByBorrowerIdAndBookIdAndReturnDateIsNull(UUID borrowerId, UUID bookId);

}

