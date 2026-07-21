package com.archana.cloudloganalyzer.controller;

import com.archana.cloudloganalyzer.entity.LogEntry;
import com.archana.cloudloganalyzer.service.LogEntryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogEntryController {

    private final LogEntryService service;

    public LogEntryController(LogEntryService service) {
        this.service = service;
    }

    @PostMapping
    public LogEntry saveLog(@RequestBody LogEntry logEntry) {
        return service.saveLog(logEntry);
    }

    @GetMapping
    public List<LogEntry> getAllLogs() {
        return service.getAllLogs();
    }

    @GetMapping("/level/{level}")
    public List<LogEntry> getByLevel(@PathVariable String level) {
        return service.getLogsByLevel(level);
    }

    @GetMapping("/service/{service}")
    public List<LogEntry> getByService(@PathVariable("service") String serviceName) {
        return service.getLogsByService(serviceName);
    }

    @GetMapping("/search/{keyword}")
    public List<LogEntry> search(@PathVariable String keyword) {
        return service.searchLogs(keyword);
    }
}