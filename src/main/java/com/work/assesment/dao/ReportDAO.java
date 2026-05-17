package com.work.assesment.dao;

import com.work.assesment.model.ReportEntry;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {
    private DataSource dataSource;
    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                int month,
                                                int year)
            throws SQLException {

        // FIX: Use try-with-resources to automatically close JDBC resources
        // FIX: Prevents connection pool exhaustion caused by unclosed resources
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM report_entries " +
                             "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                             "AND YEAR(entry_date) = ?"
             )) {
            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            try (ResultSet rs = ps.executeQuery()) {
                List<ReportEntry> entries = new ArrayList<>();
                while (rs.next()) {
                    // FIX: Existing mapping logic preserved
                    entries.add(mapRow(rs));
                }
                return entries;
            }
        }
    }
    // Existing method in original implementation
    private ReportEntry mapRow(ResultSet rs) throws SQLException {
        return null;
    }
}