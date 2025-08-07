package com.lmax.disruptor.collections;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Histogram {
    private final long[] counts;
    private long maxValue;
    private long minValue;
    private final long[] upperBounds;

    public Histogram(long[] arr_v) {
    }

    public boolean addObservation(long v) {
    }

    public void addObservations(Histogram histogram0) {
    }

    public void clear() {
    }

    public long getCount() {
    }

    public long getCountAt(int v) {
    }

    public long getFourNinesUpperBound() {
    }

    public long getMax() {
    }

    public BigDecimal getMean() {
        if(0L == this.getCount()) {
            return BigDecimal.ZERO;
        }
        long v1 = this.counts[0] <= 0L ? 0L : this.minValue;
        BigDecimal bigDecimal0 = BigDecimal.ZERO;
        for(int v = 0; v < this.upperBounds.length; ++v) {
            if(0L != this.counts[v]) {
                bigDecimal0 = bigDecimal0.add(new BigDecimal(v1 + (Math.min(this.upperBounds[v], this.maxValue) - v1) / 2L).multiply(new BigDecimal(this.counts[v])));
            }
            v1 = Math.max(this.upperBounds[v] + 1L, this.minValue);
        }
        return bigDecimal0.divide(new BigDecimal(this.getCount()), 2, RoundingMode.HALF_UP);
    }

    public long getMin() {
    }

    public int getSize() {
    }

    public long getTwoNinesUpperBound() {
        return this.getUpperBoundForFactor(0.99);
    }

    public long getUpperBoundAt(int v) {
        return this.upperBounds[v];
    }

    public long getUpperBoundForFactor(double f) {
    }

    @Override
    public String toString() {
    }

    private void trackRange(long v) {
    }

    private void validateBounds(long[] arr_v) {
    }
}

