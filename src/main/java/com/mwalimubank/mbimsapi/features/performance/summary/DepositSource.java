package com.mwalimubank.mbimsapi.features.performance.summary;

import org.springframework.stereotype.Component;

@Component
public class DepositSource implements MetricSource {

    @Override
    public MetricEnum metric() { return MetricEnum.DEPOSIT; }

    @Override
    public String selectSql() {
        return """
            SELECT DATE(TRX_DATE),
                   COALESCE(TRIM(CAST(UNIT_ID AS VARCHAR(50))), ''),
                   COALESCE(TRIM(TRX_USER_CODE), ''),
                   COALESCE(SUM(DC_AMOUNT), 0)
            FROM deposit
            WHERE TRX_DATE >= ?
            GROUP BY DATE(TRX_DATE),
                     COALESCE(TRIM(CAST(UNIT_ID AS VARCHAR(50))), ''),
                     COALESCE(TRIM(TRX_USER_CODE), '')
            """;
    }
}