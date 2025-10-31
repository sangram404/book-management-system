package com.sad.coder.scheduler;

import com.sad.coder.repository.BorrowRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Slf4j
public class OverdueScheduler {
    private final BorrowRecordRepository recordRepository;

    @Scheduled(cron = "0 0 1 * * *")
    public void flagOverdue() {
        var overdue = recordRepository.findOverdue(LocalDate.now());
        if (!overdue.isEmpty()) {
            log.info("[OverdueScheduler] overdue count: " + overdue.size());
        }else {
            log.debug("[OverdueScheduler] overdue count: " + overdue.size());
        }
    }
}
