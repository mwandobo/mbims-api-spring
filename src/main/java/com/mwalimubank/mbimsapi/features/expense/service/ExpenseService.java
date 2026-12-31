package com.mwalimubank.mbimsapi.features.expense.service;

import com.mwalimubank.mbimsapi.core.dto.PagedResponse;
import com.mwalimubank.mbimsapi.core.dto.PaginationRequest;
import com.mwalimubank.mbimsapi.features.approval.dto.ApprovalAwareDTO;
import com.mwalimubank.mbimsapi.features.approval.util.ApprovalStatusUtil;
import com.mwalimubank.mbimsapi.features.common.PageSpecs;
import com.mwalimubank.mbimsapi.features.common.services.PagedQueryService;
import com.mwalimubank.mbimsapi.features.expense.ExpenseEntity;
import com.mwalimubank.mbimsapi.features.expense.ExpenseRepository;
import com.mwalimubank.mbimsapi.features.expense.dto.ExpenseResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository repository;
    private final ApprovalStatusUtil approvalStatusUtil;
    private final PagedQueryService pagedQueryService;

    private static final Set<String> SORT_FIELDS = Set.of(
            "id", ""
    );

     private static final Map<String, String> SORT_ALIASES = Map.of(
            // frontend column id → entity field if needed eg department.name to departmentName
    );

    public PagedResponse<ExpenseResponseDTO> findAll(
            PaginationRequest pagination,
            String search
    ) {
           Specification<ExpenseEntity> spec = PageSpecs.and(
                  PageSpecs.notDeleted(),
                  PageSpecs.searchLike(search
                  )
          );

          return pagedQueryService.findAll(
                  repository,
                  spec,
                  pagination,
                  ExpenseEntity.class,
                  ExpenseEntity::getId,
                  ExpenseResponseDTO::fromEntity,
                  ExpenseResponseDTO::setApprovalStatus,
                  SORT_FIELDS,
                  SORT_ALIASES
          );
    }

    public ApprovalAwareDTO<ExpenseResponseDTO> findOne(Long id) {
        ExpenseEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Expense not found"));
        return approvalStatusUtil.attachApprovalInfo(
                ExpenseResponseDTO.fromEntity(entity),
                entity
        );
    }

    @Transactional
    public void delete(Long id, boolean soft) {
        ExpenseEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Expense not found"));
        if (soft) {
            entity.setDeleted(true);
            repository.save(entity);
        } else {
            repository.delete(entity);
        }
    }
}
