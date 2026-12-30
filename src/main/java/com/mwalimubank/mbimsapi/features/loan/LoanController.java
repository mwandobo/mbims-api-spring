package com.mwalimubank.mbimsapi.features.loan;

import com.mwalimubank.mbimsapi.core.dto.ApiResponse;
import com.mwalimubank.mbimsapi.core.dto.PagedResponse;
import com.mwalimubank.mbimsapi.core.dto.PaginationRequest;
import com.mwalimubank.mbimsapi.features.approval.dto.ApprovalAwareDTO;
import com.mwalimubank.mbimsapi.features.loan.dto.LoanResponseDTO;
import com.mwalimubank.mbimsapi.features.loan.service.LoanService;
import com.mwalimubank.mbimsapi.features.loan.service.LoanSyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService service;
    private final LoanSyncService depositSyncService;

    @GetMapping
    public PagedResponse<LoanResponseDTO> findAll(
            PaginationRequest pagination,
            @RequestParam(required = false) String search) {
        return service.findAll(pagination, search);
    }

    @GetMapping("/{id}")
    public ApprovalAwareDTO<LoanResponseDTO> findOne(@PathVariable Long id) {
        return service.findOne(id);
    }


    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id,
                                    @RequestParam(name = "soft", defaultValue = "false") boolean soft) {
        service.delete(id, soft);
        return ApiResponse.success(null);
    }

    @PostMapping("/sync")
    public ApiResponse<String> syncDeposits() {
        depositSyncService.syncLoansAsync();
        return ApiResponse.success("Loan sync started");
    }
}
