package com.mwalimubank.mbimsapi.features.loan.service;

import com.mwalimubank.mbimsapi.core.dto.PagedResponse;
import com.mwalimubank.mbimsapi.core.dto.PaginationRequest;
import com.mwalimubank.mbimsapi.core.services.CurrentUserService;
import com.mwalimubank.mbimsapi.features.approval.dto.ApprovalAwareDTO;
import com.mwalimubank.mbimsapi.features.approval.util.ApprovalStatusUtil;
import com.mwalimubank.mbimsapi.features.common.PageSpecs;
import com.mwalimubank.mbimsapi.features.common.services.PagedQueryService;
import com.mwalimubank.mbimsapi.features.loan.LoanEntity;
import com.mwalimubank.mbimsapi.features.loan.LoanRepository;
import com.mwalimubank.mbimsapi.features.loan.dto.LoanResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository repository;
    private final ApprovalStatusUtil approvalStatusUtil;
    private final CurrentUserService currentUserService;
    private final PagedQueryService pagedQueryService;

    private static final Set<String> SORT_FIELDS = Set.of(
            "id", ""
    );

     private static final Map<String, String> SORT_ALIASES = Map.of(
            // frontend column id → entity field if needed eg department.name to departmentName
    );

    public PagedResponse<LoanResponseDTO> findAll(
            PaginationRequest pagination,
            String search
    ) {
           Specification<LoanEntity> spec = PageSpecs.and(
                  PageSpecs.notDeleted(),
                  PageSpecs.searchLike(search
                  )
          );

          return pagedQueryService.findAll(
                  repository,
                  spec,
                  pagination,
                  LoanEntity.class,
                  LoanEntity::getId,
                  LoanResponseDTO::fromEntity,
                  LoanResponseDTO::setApprovalStatus,
                  SORT_FIELDS,
                  SORT_ALIASES
          );
    }


    public ApprovalAwareDTO<LoanResponseDTO> findOne(Long id) {
        LoanEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Deposit not found"));
        return approvalStatusUtil.attachApprovalInfo(
                LoanResponseDTO.fromEntity(entity),
                entity
        );
    }

    @Transactional
    public void delete(Long id, boolean soft) {
        LoanEntity entity = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Deposit not found"));
        if (soft) {
            entity.setDeleted(true);
            repository.save(entity);
        } else {
            repository.delete(entity);
        }
    }
}
