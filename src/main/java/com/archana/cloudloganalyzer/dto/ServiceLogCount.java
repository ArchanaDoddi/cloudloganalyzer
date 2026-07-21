package com.archana.cloudloganalyzer.dto;

public class ServiceLogCount {

    private String serviceName;
    private Long count;

    public ServiceLogCount(String serviceName, Long count) {
        this.serviceName = serviceName;
        this.count = count;
    }

    public String getServiceName() {
        return serviceName;
    }

    public Long getCount() {
        return count;
    }
}