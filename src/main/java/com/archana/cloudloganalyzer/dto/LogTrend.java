package com.archana.cloudloganalyzer.dto;

public class LogTrend {

    private String date;
    private Long count;

    public LogTrend(String date, Long count) {
        this.date = date;
        this.count = count;
    }

    public String getDate() {
        return date;
    }

    public Long getCount() {
        return count;
    }
}