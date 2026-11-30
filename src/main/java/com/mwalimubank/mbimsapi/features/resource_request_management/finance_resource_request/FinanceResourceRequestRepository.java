package com.mwalimubank.mbimsapi.features.resource_request_management.finance_resource_request;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface FinanceResourceRequestRepository extends JpaRepository<FinanceResourceRequestEntity, Long> , JpaSpecificationExecutor<FinanceResourceRequestEntity>{
    Optional<FinanceResourceRequestEntity> findByName(String name);
}
