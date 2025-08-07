package com.amazonaws.metrics;

public class SimpleServiceMetricType extends SimpleMetricType implements ServiceMetricType {
    private final String name;
    private final String serviceName;

    public SimpleServiceMetricType(String s, String s1) {
    }

    @Override  // com.amazonaws.metrics.ServiceMetricType
    public String getServiceName() {
    }

    @Override  // com.amazonaws.metrics.SimpleMetricType, com.amazonaws.metrics.MetricType
    public String name() {
    }
}

