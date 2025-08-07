package com.amazonaws.util;

import com.amazonaws.metrics.ServiceMetricType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AWSServiceMetrics extends Enum implements ServiceMetricType {
    private static final AWSServiceMetrics[] $VALUES;
    public static final enum AWSServiceMetrics HttpClientGetConnectionTime;
    private final String serviceName;

    static {
    }

    private AWSServiceMetrics(String s, int v, String s1) {
        super(s, v);
        this.serviceName = s1;
    }

    @Override  // com.amazonaws.metrics.ServiceMetricType
    public String getServiceName() {
    }

    public static AWSServiceMetrics valueOf(String s) {
        return (AWSServiceMetrics)Enum.valueOf(AWSServiceMetrics.class, s);
    }

    public static AWSServiceMetrics[] values() {
    }
}

