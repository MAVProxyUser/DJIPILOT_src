package com.amazonaws.metrics;

public abstract class MetricCollector {
    public interface Factory {
        MetricCollector getInstance();
    }

    public static final MetricCollector NONE;

    static {
    }

    public abstract RequestMetricCollector getRequestMetricCollector();

    public abstract ServiceMetricCollector getServiceMetricCollector();

    public abstract boolean isEnabled();

    public abstract boolean start();

    public abstract boolean stop();

    final class com.amazonaws.metrics.MetricCollector.1 extends MetricCollector {
        @Override  // com.amazonaws.metrics.MetricCollector
        public RequestMetricCollector getRequestMetricCollector() {
        }

        @Override  // com.amazonaws.metrics.MetricCollector
        public ServiceMetricCollector getServiceMetricCollector() {
        }

        @Override  // com.amazonaws.metrics.MetricCollector
        public boolean isEnabled() {
        }

        @Override  // com.amazonaws.metrics.MetricCollector
        public boolean start() {
        }

        @Override  // com.amazonaws.metrics.MetricCollector
        public boolean stop() {
        }
    }

}

