package com.mwalimubank.mbimsapi.features.performance.repository;

import com.mwalimubank.mbimsapi.features.performance.dto.IndividualPerformanceDTO;
import com.mwalimubank.mbimsapi.features.performance.dto.UnitPerformanceDTO;
import com.mwalimubank.mbimsapi.features.performance.summary.MetricEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.data.geo.Metric;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PerformanceSummaryRepository  {
    private final JdbcTemplate jdbc;

    private static final String TOTALS = """
        COALESCE(SUM(CASE WHEN s.METRIC='CUSTOMER' THEN s.AMOUNT END),0) AS CUSTOMER,
        COALESCE(SUM(CASE WHEN s.METRIC='DEPOSIT'  THEN s.AMOUNT END),0) AS DEPOSIT,
        COALESCE(SUM(CASE WHEN s.METRIC='LOAN'     THEN s.AMOUNT END),0) AS LOAN,
        COALESCE(SUM(CASE WHEN s.METRIC='EXPENSE'  THEN s.AMOUNT END),0) AS EXPENSE
        """;

    public List<UnitPerformanceDTO> units(MetricEnum sortBy, int limit) {
        String sql = "SELECT u.id AS ID, u.code AS CODE, u.name AS NAME, " + TOTALS + """
            FROM MBIMS.unit u
            LEFT JOIN MBIMS.PERFORMANCE_SUMMARY s ON s.UNIT_CODE = u.code
            WHERE u.deleted = 0
            GROUP BY u.id, u.code, u.name
            """ + " ORDER BY " + sortBy.name() + " DESC FETCH FIRST " + limit + " ROWS ONLY";

        return jdbc.query(sql, (rs, i) -> {
            var d = new UnitPerformanceDTO();
            d.setUnitId(rs.getLong("ID"));
            d.setUnitCode(rs.getString("CODE"));
            d.setUnitName(rs.getString("NAME"));
            d.setCustomerOnboarding(rs.getLong("CUSTOMER"));
            d.setDeposits(rs.getBigDecimal("DEPOSIT"));
            d.setLoans(rs.getBigDecimal("LOAN"));
            d.setExpenses(rs.getBigDecimal("EXPENSE"));
            return d;
        });
    }

    public List<IndividualPerformanceDTO> individuals(MetricEnum sortBy, int limit) {
        String sql = "SELECT e.id AS ID, e.staff_no AS STAFF_NO, e.name AS NAME, "+ "COALESCE(p.name,'') AS ROLE_NAME, COALESCE(u.name,'') AS UNIT_NAME, " + TOTALS + """
            FROM MBIMS.employee e
            LEFT JOIN MBIMS.position p ON p.id = e.position_id
            LEFT JOIN MBIMS.unit u ON u.id = e.unit_id
            LEFT JOIN MBIMS.PERFORMANCE_SUMMARY s ON s.EMPLOYEE_CODE = e.staff_no
            WHERE e.deleted = 0
            GROUP BY e.id, e.staff_no, e.name, p.name, u.name
            """ + " ORDER BY " + sortBy.name() + " DESC FETCH FIRST " + limit + " ROWS ONLY";
        return jdbc.query(sql, (rs, i) -> {
            var d = new IndividualPerformanceDTO();
            d.setEmployeeId(rs.getLong("ID"));
            d.setStaffNo(rs.getString("STAFF_NO"));
            d.setName(rs.getString("NAME"));
            d.setRole(rs.getString("ROLE_NAME"));
            d.setUnit(rs.getString("UNIT_NAME"));
            d.setCustomerOnboarding(rs.getLong("CUSTOMER"));
            d.setDeposits(rs.getBigDecimal("DEPOSIT"));
            d.setLoans(rs.getBigDecimal("LOAN"));
            return d;
        });
    }

}