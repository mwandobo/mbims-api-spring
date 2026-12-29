package com.mwalimubank.mbimsapi.features.performance.summary;

import com.mwalimubank.mbimsapi.features.performance.repository.PerformanceSummaryJpaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class SummaryWriter {
    private final PerformanceSummaryJpaRepository repository; // JPA
    private final JdbcTemplate jdbc;

    @Transactional
    public void refresh(MetricSource source) {
        MetricEnum metric = source.metric();

        LocalDate from = source.fullRefresh() || !repository.existsByIdMetric(metric) // JPA used here
                ? LocalDate.of(1900, 1, 1)
                : LocalDate.now().minusDays(7);

        repository.deleteFrom(metric, from); // and here

        jdbc.update("INSERT INTO PERFORMANCE_SUMMARY (TXN_DATE, UNIT_CODE, EMPLOYEE_CODE, AMOUNT, METRIC) "
                        + "SELECT t.*, '" + metric.name() + "' FROM (" + source.selectSql() + ") t",
                Timestamp.valueOf(from.atStartOfDay()));
    }
}

