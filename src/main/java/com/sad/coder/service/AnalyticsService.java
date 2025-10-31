package com.sad.coder.service;


import com.sad.coder.dto.BorrowerActivityDto;
import com.sad.coder.dto.TopBorrowedDto;
import com.sad.coder.repository.BorrowRecordRepository;
import com.sad.coder.repository.projection.BorrowerActivityProjection;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {
    private final BorrowRecordRepository recordRepository;

    public List<TopBorrowedDto> topBorrowed(int limit) {
        return recordRepository.findTopBorrowedBooks(PageRequest.of(0, limit))
                .stream().map(p -> TopBorrowedDto.builder()
                        .bookId(p.getBookId())
                        .title(p.getTitle())
                        .borrowCount(p.getBorrowCount())
                        .build()).collect(Collectors.toList());
    }

    public List<BorrowerActivityDto> borrowerActivity() {
        LocalDate today = LocalDate.now();
        List<BorrowerActivityProjection> list = recordRepository.findBorrowerActivity(today);
        return list.stream().map(p -> BorrowerActivityDto.builder()
                .borrowerId(p.getBorrowerId())
                .name(p.getName())
                .totalBorrowed(p.getTotalBorrowed())
                .overdueCount(p.getOverdueCount())
                .totalFines(p.getTotalFines())
                .build()).collect(Collectors.toList());
    }
}

