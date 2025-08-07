package com.amazonaws.metrics;

import com.amazonaws.Request;
import com.amazonaws.Response;

public abstract class RequestMetricCollector {
    public interface Factory {
        RequestMetricCollector getRequestMetricCollector();
    }

    public static final RequestMetricCollector NONE;

    static {
    }

    public abstract void collectMetrics(Request arg1, Response arg2);

    public boolean isEnabled() {
    }

    final class com.amazonaws.metrics.RequestMetricCollector.1 extends RequestMetricCollector {
        @Override  // com.amazonaws.metrics.RequestMetricCollector
        public void collectMetrics(Request request0, Response response0) {
        }

        @Override  // com.amazonaws.metrics.RequestMetricCollector
        public boolean isEnabled() {
        }
    }

}

