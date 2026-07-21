package com.archana.cloudloganalyzer.service;

import com.archana.cloudloganalyzer.entity.LogEntry;
import com.opencsv.CSVWriter;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.util.List;

@Service
public class CsvExportService {

    public void export(List<LogEntry> logs, PrintWriter writer) {

        CSVWriter csvWriter = new CSVWriter(writer);

        csvWriter.writeNext(new String[]{
                "ID",
                "Level",
                "Service",
                "Message",
                "Timestamp"
        });

        for (LogEntry log : logs) {

            csvWriter.writeNext(new String[]{
                    String.valueOf(log.getId()),
                    log.getLogLevel(),
                    log.getServiceName(),
                    log.getMessage(),
                    log.getTimestamp().toString()
            }, true);

        }

        try {
            csvWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}