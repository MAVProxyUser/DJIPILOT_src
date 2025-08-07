package com.amazonaws.metrics;

public abstract class ByteThroughputProvider {
    private int byteCount;
    private long duration;
    private final ThroughputMetricType throughputType;

    protected ByteThroughputProvider(ThroughputMetricType throughputMetricType0) {
    }

    public int getByteCount() {
    }

    public long getDurationNano() {
    }

    public String getProviderId() {
        return super.toString();
    }

    public ThroughputMetricType getThroughputMetricType() {
    }

    protected void increment(int v, long v1) {
        this.byteCount += v;
        this.duration += System.nanoTime() - v1;
    }

    protected void reset() {
    }

    @Override
    public String toString() {
    }
}

