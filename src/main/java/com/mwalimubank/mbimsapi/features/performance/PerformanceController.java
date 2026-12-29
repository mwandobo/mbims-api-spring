package com.mwalimubank.mbimsapi.features.performance;

import com.mwalimubank.mbimsapi.features.performance.dto.IndividualPerformanceDTO;
import com.mwalimubank.mbimsapi.features.performance.dto.UnitPerformanceDTO;
import com.mwalimubank.mbimsapi.features.performance.summary.MetricEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/performances")
@RequiredArgsConstructor
public class PerformanceController {

    private final PerformanceService service;


    @GetMapping("/individual-stats")
    public List<IndividualPerformanceDTO> individualStats(
            @RequestParam(defaultValue = "CUSTOMER") MetricEnum sortBy,
            @RequestParam(required = false) Integer limit) {
        return service.findIndividualStats(sortBy, limit);
    }

    @GetMapping("/unit-stats")
    public List<UnitPerformanceDTO> unitStats(
            @RequestParam(defaultValue = "CUSTOMER") MetricEnum sortBy,
            @RequestParam(required = false) Integer limit) {
        return service.findUnitStats(sortBy, limit);
    }
}