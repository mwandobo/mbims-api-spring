package com.mwalimubank.mbimsapi.features.performance.summary;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class SummaryScheduler {
    private final List<MetricSource> sources;
    private final SummaryWriter writer;

    @Scheduled(fixedDelay = 5, timeUnit = TimeUnit.MINUTES)
    public void run() {
        sources.forEach(writer::refresh);
    }
}