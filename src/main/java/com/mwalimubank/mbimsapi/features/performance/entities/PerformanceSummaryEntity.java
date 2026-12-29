package com.mwalimubank.mbimsapi.features.performance.entities;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Entity
@Table( name = "PERFORMANCE_SUMMARY")
@Getter
@Setter
@NoArgsConstructor

public class PerformanceSummaryEntity {

    @EmbeddedId
    private PerformanceSummaryId id;

    @Column(name = "AMOUNT", precision = 31, scale = 2, nullable = false)
    private BigDecimal amount;
}
