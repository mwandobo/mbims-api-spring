package com.mwalimubank.mbimsapi.features.performance;

import com.mwalimubank.mbimsapi.features.performance.dto.IndividualPerformanceDTO;
import com.mwalimubank.mbimsapi.features.performance.dto.UnitPerformanceDTO;
import com.mwalimubank.mbimsapi.features.performance.repository.PerformanceSummaryRepository;
import com.mwalimubank.mbimsapi.features.performance.summary.MetricEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PerformanceService {
    private final PerformanceSummaryRepository repo;

    public List<UnitPerformanceDTO> findUnitStats(MetricEnum sortBy, Integer limit) {
        return repo.units(sortBy, toRows(limit));
    }

    public List<IndividualPerformanceDTO> findIndividualStats(MetricEnum sortBy, Integer limit) {
        return repo.individuals(sortBy, toRows(limit));
    }

    // no limit means return all
    private int toRows(Integer limit) {
        return limit == null ? Integer.MAX_VALUE : Math.max(1, limit);
    }
}