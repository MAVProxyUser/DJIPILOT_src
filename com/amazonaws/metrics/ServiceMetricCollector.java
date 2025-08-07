package com.amazonaws.metrics;

public abstract class ServiceMetricCollector {
    public interface Factory {
        ServiceMetricCollector getServiceMetricCollector();
    }

    public static final ServiceMetricCollector NONE;

    static {
        ServiceMetricCollector.NONE = new ServiceMetricCollector() {
            @Override  // com.amazonaws.metrics.ServiceMetricCollector
            public void collectByteThroughput(ByteThroughputProvider byteThroughputProvider0) {
            }

            @Override  // com.amazonaws.metrics.ServiceMetricCollector
            public void collectLatency(ServiceLatencyProvider serviceLatencyProvider0) {
            }

            @Override  // com.amazonaws.metrics.ServiceMetricCollector
            public boolean isEnabled() {
            }
        };
    }

    public abstract void collectByteThroughput(ByteThroughputProvider arg1);

    public abstract void collectLatency(ServiceLatencyProvider arg1);

    public boolean isEnabled() {
    }
}

