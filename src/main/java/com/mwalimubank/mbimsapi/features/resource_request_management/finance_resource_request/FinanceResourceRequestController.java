package com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request;

import com.mwalimubank.mbimsapi.core.dto.ApiResponse;
import com.mwalimubank.mbimsapi.core.dto.PagedResponse;
import com.mwalimubank.mbimsapi.core.dto.PaginationRequest;
import com.mwalimubank.mbimsapi.features.approval.dto.ApprovalAwareDTO;
import com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request.dto.CreateFinanceResourceRequestDTO;
import com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request.dto.FinanceResourceRequestResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/resource-request/finance-resource-request")
@RequiredArgsConstructor
public class FinanceResourceRequestController {

    private final FinanceResourceRequestService service;

    @GetMapping
    public PagedResponse<FinanceResourceRequestResponseDTO> findAll(
            PaginationRequest pagination,
            @RequestParam(required = false) String search) {
        return service.findAll(pagination, search);
    }

    @PostMapping
    public FinanceResourceRequestResponseDTO create(@RequestBody CreateFinanceResourceRequestDTO request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public ApprovalAwareDTO<FinanceResourceRequestResponseDTO> findOne(@PathVariable Long id) {
        return service.findOne(id);
    }

    @PatchMapping("/{id}")
    public FinanceResourceRequestResponseDTO update(@PathVariable Long id, @RequestBody CreateFinanceResourceRequestDTO request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id,
                                    @RequestParam(name = "soft", defaultValue = "false") boolean soft) {
        service.delete(id, soft);
        return ApiResponse.success(null);
    }

    @GetMapping("/{id}/submit")
    public ApiResponse<String> submit(@PathVariable Long id) {
        String message = service.submit(id);
        return ApiResponse.success(message);
    }
}
