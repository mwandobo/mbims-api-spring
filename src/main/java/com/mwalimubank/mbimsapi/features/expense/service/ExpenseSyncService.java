package com.mwalimubank.mbimsapi.features.expense.service;

import com.mwalimubank.mbimsapi.features.expense.ExpenseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class ExpenseSyncService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseSyncService self;

    public ExpenseSyncService(
            ExpenseRepository expenseRepository,
            @Lazy ExpenseSyncService self) {
        this.expenseRepository = expenseRepository;
        this.self = self;
    }

    @Async
    public void syncExpensesAsync() {
        log.info("Async expense sync started...");
        try {
            int processed = self.syncExpenses();
            log.info("Async expense sync finished. Processed: {}", processed);
        } catch (Exception e) {
            log.error("Async expense sync failed", e);
        }
    }

    @Transactional
    public int syncExpenses() {
        log.info("Starting expense sync from PROFITS.GLI_TRX_EXTRACT → MBIMS.transaction (expense products)...");
        int processed = expenseRepository.upsertExpenseTransactions();
        log.info("Expense sync completed. Rows affected: {}", processed);
        return processed;
    }

    @Scheduled(cron = "0 30 22 * * *")
    public void scheduledExpenseSync() {
        log.info("=== Scheduled Expense Sync started ===");
        try {
            int processed = self.syncExpenses();
            log.info("=== Scheduled Expense Sync finished. Processed: {} ===", processed);
        } catch (Exception e) {
            log.error("=== Scheduled Expense Sync failed ===", e);
        }
    }
}