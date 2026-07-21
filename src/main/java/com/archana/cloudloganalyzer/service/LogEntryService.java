package com.archana.cloudloganalyzer.service;

import com.archana.cloudloganalyzer.dto.LogTrend;
import com.archana.cloudloganalyzer.dto.ServiceLogCount;
import com.archana.cloudloganalyzer.entity.LogEntry;
import com.archana.cloudloganalyzer.repository.LogEntryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogEntryService {

    private final LogEntryRepository repository;

    public LogEntryService(LogEntryRepository repository) {
        this.repository = repository;
    }

    // ===================== CRUD =====================

    public List<LogEntry> getAllLogs() {
        return repository.findAll();
    }

    public LogEntry getLogById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void addLog(LogEntry log) {
        repository.save(log);
    }

    public void updateLog(LogEntry log) {
        repository.save(log);
    }

    public void deleteLog(Long id) {
        repository.deleteById(id);
    }

    // ===================== FILTERS =====================

    public List<LogEntry> getLogsByLevel(String level) {
        return repository.findByLogLevel(level);
    }

    public List<LogEntry> getLogsByService(String serviceName) {
        return repository.findByServiceName(serviceName);
    }

    public List<LogEntry> searchLogs(String keyword) {
        return repository.findByMessageContainingIgnoreCase(keyword);
    }

    public List<LogEntry> getLogsBetween(LocalDateTime start,
                                         LocalDateTime end) {
        return repository.findByTimestampBetween(start, end);
    }

    // ===================== DASHBOARD =====================

    public long getTotalLogs() {
        return repository.count();
    }

    public long getInfoLogs() {
        return repository.countByLogLevel("INFO");
    }

    public long getWarnLogs() {
        return repository.countByLogLevel("WARN");
    }

    public long getErrorLogs() {
        return repository.countByLogLevel("ERROR");
    }

    // ===================== BAR CHART =====================

    public List<ServiceLogCount> getServiceStatistics() {
        return repository.countLogsByService();
    }

    // ===================== LINE CHART =====================


}