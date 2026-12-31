package com.mwalimubank.mbimsapi.features.expense;

import com.mwalimubank.mbimsapi.core.dto.ApiResponse;
import com.mwalimubank.mbimsapi.core.dto.PagedResponse;
import com.mwalimubank.mbimsapi.core.dto.PaginationRequest;
import com.mwalimubank.mbimsapi.features.expense.dto.ExpenseResponseDTO;
import com.mwalimubank.mbimsapi.features.expense.service.ExpenseSyncService;
import com.mwalimubank.mbimsapi.features.expense.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;
    private final ExpenseSyncService depositSyncService;

    @GetMapping
    public PagedResponse<ExpenseResponseDTO> findAll(
            PaginationRequest pagination,
            @RequestParam(required = false) String search) {
        return service.findAll(pagination, search);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id,
                                    @RequestParam(name = "soft", defaultValue = "false") boolean soft) {
        service.delete(id, soft);
        return ApiResponse.success(null);
    }

    @PostMapping("/sync")
    public ApiResponse<String> synExpenses() {
        depositSyncService.syncExpensesAsync();
        return ApiResponse.success("Expense sync started");
    }
}
