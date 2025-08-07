package com.amazonaws.metrics;

class ByteThroughputHelper extends ByteThroughputProvider {
    private static final int REPORT_INTERVAL_SECS;

    ByteThroughputHelper(ThroughputMetricType throughputMetricType0) {
    }

    @Override  // com.amazonaws.metrics.ByteThroughputProvider
    public void increment(int v, long v1) {
    }

    void reportMetrics() {
        if(this.getByteCount() > 0) {
            AwsSdkMetrics.getServiceMetricCollector().collectByteThroughput(this);
            this.reset();
        }
    }

    long startTiming() {
    }
}

