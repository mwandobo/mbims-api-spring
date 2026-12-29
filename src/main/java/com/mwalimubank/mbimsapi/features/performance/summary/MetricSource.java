package com.mwalimubank.mbimsapi.features.performance.summary;

public interface MetricSource {
    MetricEnum metric();
    String selectSql();
    default boolean fullRefresh() {
        return false;
    }// returns date, unit, employee, amount; one "?" = from date
}