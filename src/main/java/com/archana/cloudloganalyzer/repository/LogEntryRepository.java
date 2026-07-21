package com.archana.cloudloganalyzer.repository;

import com.archana.cloudloganalyzer.dto.LogTrend;
import com.archana.cloudloganalyzer.dto.ServiceLogCount;
import com.archana.cloudloganalyzer.entity.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface LogEntryRepository extends JpaRepository<LogEntry, Long> {

    // Filter by Log Level
    List<LogEntry> findByLogLevel(String logLevel);

    // Filter by Service Name
    List<LogEntry> findByServiceName(String serviceName);

    // Search by Message
    List<LogEntry> findByMessageContainingIgnoreCase(String keyword);

    // Date Range Filter
    List<LogEntry> findByTimestampBetween(LocalDateTime start,
                                          LocalDateTime end);

    // Dashboard Statistics
    long countByLogLevel(String logLevel);

    // Logs grouped by Service
    @Query("""
            SELECT new com.archana.cloudloganalyzer.dto.ServiceLogCount(
                l.serviceName,
                COUNT(l)
            )
            FROM LogEntry l
            GROUP BY l.serviceName
            ORDER BY COUNT(l) DESC
            """)
    List<ServiceLogCount> countLogsByService();



}