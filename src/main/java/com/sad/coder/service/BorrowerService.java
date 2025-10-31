package com.sad.coder.service;

import com.sad.coder.dto.BorrowerDto;
import com.sad.coder.dto.CreateBorrowerRequest;
import com.sad.coder.entity.BorrowRecord;
import com.sad.coder.entity.Borrower;
import com.sad.coder.exception.BookManagementException;
import com.sad.coder.mapper.BorrowerMapper;
import com.sad.coder.repository.BorrowRecordRepository;
import com.sad.coder.repository.BorrowerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static com.sad.coder.exception.BookManagementException.buildBookManagementException;

@Service
@RequiredArgsConstructor
public class BorrowerService {
    private final BorrowerRepository borrowerRepository;
    private final BorrowRecordRepository recordRepository;

    @Transactional
    public BorrowerDto create(CreateBorrowerRequest req) {
        Borrower b = Borrower.builder()
                .name(req.getName())
                .email(req.getEmail())
                .membershipType(req.getMembershipType() == null ? Borrower.MembershipType.BASIC : Borrower.MembershipType.valueOf(req.getMembershipType()))
                .build();


        b.setMaxBorrowLimit(b.getMembershipType() == Borrower.MembershipType.PREMIUM ? 5 : 2);
        borrowerRepository.save(b);
        return BorrowerMapper.toDto(b);
    }

    public List<com.sad.coder.dto.BorrowRecordDto> getBorrowHistory(UUID borrowerId) {
        borrowerRepository.findById(borrowerId).orElseThrow(() -> buildBookManagementException(BookManagementException.Code.BMS_007,"INVALID", HttpStatus.BAD_REQUEST));
        List<BorrowRecord> list = recordRepository.findByBorrowerId(borrowerId);
        return list.stream().map(com.sad.coder.mapper.BorrowRecordMapper::toDto).collect(Collectors.toList());
    }

    public List<BorrowerDto> getOverdueBorrowers() {
        List<BorrowRecord> overdue = recordRepository.findOverdue(LocalDate.now());
        Map<UUID, Borrower> map = new HashMap<>();
        overdue.forEach(r -> map.put(r.getBorrower().getId(), r.getBorrower()));
        return map.values().stream().map(BorrowerMapper::toDto).collect(Collectors.toList());
    }
}
