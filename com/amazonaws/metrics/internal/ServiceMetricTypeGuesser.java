package com.amazonaws.metrics.internal;

import com.amazonaws.Request;
import com.amazonaws.metrics.ThroughputMetricType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ServiceMetricTypeGuesser extends Enum {
    private static final ServiceMetricTypeGuesser[] $VALUES;

    static {
    }

    private ServiceMetricTypeGuesser(String s, int v) {
    }

    public static ThroughputMetricType guessThroughputMetricType(Request request0, String s, String s1) {
    }

    public static ServiceMetricTypeGuesser valueOf(String s) {
        return (ServiceMetricTypeGuesser)Enum.valueOf(ServiceMetricTypeGuesser.class, s);
    }

    public static ServiceMetricTypeGuesser[] values() {
    }
}

