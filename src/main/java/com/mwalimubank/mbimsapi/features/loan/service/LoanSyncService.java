package com.mwalimubank.mbimsapi.features.loan.service;

import com.mwalimubank.mbimsapi.features.loan.LoanRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class LoanSyncService {

    private final LoanRepository repository;
    private final LoanSyncService self;

    public LoanSyncService(
            LoanRepository loanRepository,
            @Lazy LoanSyncService self) {
        this.repository = loanRepository;
        this.self = self;
    }

    @Async
    public void syncLoansAsync() {
        log.info("Async loan sync started...");
        try {
            int processed = self.syncLoans();
            log.info("Async loan sync finished. Processed: {}", processed);
        } catch (Exception e) {
            log.error("Async loan sync failed", e);
        }
    }

    @Transactional
    public int syncLoans() {
        log.info("Starting loan sync from PROFITS.GLI_TRX_EXTRACT → MBIMS.transaction (loan products)...");
        int processed = repository.upsertLoanTransactions();
        log.info("Deposit sync completed. Rows affected: {}", processed);
        return processed;
    }

    @Scheduled(cron = "0 30 22 * * *")
    public void scheduledLoanSync() {
        log.info("=== Scheduled Deposit Sync started ===");
        try {
            int processed = self.syncLoans();
            log.info("=== Scheduled Deposit Sync finished. Processed: {} ===", processed);
        } catch (Exception e) {
            log.error("=== Scheduled Deposit Sync failed ===", e);
        }
    }
}