package com.amazonaws.metrics;

public class ServiceLatencyProvider {
    private long endNano;
    private final ServiceMetricType serviceMetricType;
    private final long startNano;

    public ServiceLatencyProvider(ServiceMetricType serviceMetricType0) {
    }

    public ServiceLatencyProvider endTiming() {
    }

    public double getDurationMilli() {
    }

    public String getProviderId() {
    }

    public ServiceMetricType getServiceMetricType() {
    }

    @Override
    public String toString() {
    }
}

