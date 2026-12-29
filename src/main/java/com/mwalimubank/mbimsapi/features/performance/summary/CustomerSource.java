package com.mwalimubank.mbimsapi.features.performance.summary;

import org.springframework.stereotype.Component;

@Component
public class CustomerSource implements MetricSource {

    @Override
    public MetricEnum metric() { return MetricEnum.CUSTOMER; }

    @Override
    public boolean fullRefresh() { return true; }

    @Override
    public String selectSql() {
        return """
            SELECT DATE(CREATED_AT),
                   COALESCE(TRIM(unit_code), ''),
                   COALESCE(TRIM(employee_code), ''),
                   COUNT(*)
            FROM customer
            WHERE deleted = 0 AND CREATED_AT >= ?
            GROUP BY DATE(CREATED_AT),
                     COALESCE(TRIM(unit_code), ''),
                     COALESCE(TRIM(employee_code), '')
            """;
    }
}