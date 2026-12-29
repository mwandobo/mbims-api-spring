package com.mwalimubank.mbimsapi.features.performance.repository;

import com.mwalimubank.mbimsapi.features.performance.entities.PerformanceSummaryEntity;
import com.mwalimubank.mbimsapi.features.performance.entities.PerformanceSummaryId;
import com.mwalimubank.mbimsapi.features.performance.summary.MetricEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface PerformanceSummaryJpaRepository
        extends JpaRepository<PerformanceSummaryEntity, PerformanceSummaryId> {

    boolean existsByIdMetric(MetricEnum metric);

    @Modifying
    @Query("delete from PerformanceSummaryEntity s where s.id.metric = :metric and s.id.txnDate >= :from")
    void deleteFrom(@Param("metric") MetricEnum metric, @Param("from") LocalDate from);
}