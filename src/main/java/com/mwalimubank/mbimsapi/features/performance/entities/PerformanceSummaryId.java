package com.mwalimubank.mbimsapi.features.performance.entities;

import com.mwalimubank.mbimsapi.features.performance.summary.MetricEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.io.Serializable;
import java.time.LocalDate;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceSummaryId implements Serializable {

    @Enumerated(EnumType.STRING)
    @Column(name = "METRIC", length = 10, nullable = false)
    private MetricEnum metric;

    @Column(name = "TXN_DATE", nullable = false)
    private LocalDate txnDate;

    @Column(name = "UNIT_CODE", length = 50, nullable = false)
    private String unitCode;

    @Column(name = "EMPLOYEE_CODE", length = 50, nullable = false)
    private String employeeCode;
}