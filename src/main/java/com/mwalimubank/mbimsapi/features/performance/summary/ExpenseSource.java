package com.mwalimubank.mbimsapi.features.performance.summary;

import org.springframework.stereotype.Component;

@Component
public class ExpenseSource implements MetricSource {

    @Override
    public MetricEnum metric() { return MetricEnum.EXPENSE; }

    @Override
    public String selectSql() {
        return """
            SELECT DATE(TRX_DATE),
                   COALESCE(TRIM(CAST(UNIT_ID AS VARCHAR(50))), ''),
                   COALESCE(TRIM(TRX_USER_CODE), ''),
                   COALESCE(SUM(DC_AMOUNT), 0)
            FROM MBIMS.expense
            WHERE deleted = 0 AND TRX_DATE >= ?
            GROUP BY DATE(TRX_DATE),
                     COALESCE(TRIM(CAST(UNIT_ID AS VARCHAR(50))), ''),
                     COALESCE(TRIM(TRX_USER_CODE), '')
            """;
    }
}