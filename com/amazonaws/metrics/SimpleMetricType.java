package com.amazonaws.metrics;

public abstract class SimpleMetricType implements MetricType {
    @Override
    public final boolean equals(Object object0) {
    }

    @Override
    public final int hashCode() {
    }

    @Override  // com.amazonaws.metrics.MetricType
    public abstract String name();

    @Override
    public final String toString() {
    }
}

