package com.google.android.exoplayer.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public final class SlidingPercentile {
    static class Sample {
        public int index;
        public float value;
        public int weight;

        private Sample() {
        }

        Sample(com.google.android.exoplayer.util.SlidingPercentile.1 slidingPercentile$10) {
        }
    }

    private static final Comparator INDEX_COMPARATOR;
    private static final int MAX_RECYCLED_SAMPLES;
    private static final int SORT_ORDER_BY_INDEX;
    private static final int SORT_ORDER_BY_VALUE;
    private static final int SORT_ORDER_NONE;
    private static final Comparator VALUE_COMPARATOR;
    private int currentSortOrder;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private final Sample[] recycledSamples;
    private final ArrayList samples;
    private int totalWeight;

    static {
    }

    public SlidingPercentile(int v) {
    }

    public void addSample(int v, float f) {
    }

    private void ensureSortedByIndex() {
    }

    private void ensureSortedByValue() {
        if(this.currentSortOrder != 0) {
            Collections.sort(this.samples, SlidingPercentile.VALUE_COMPARATOR);
            this.currentSortOrder = 0;
        }
    }

    public float getPercentile(float f) {
    }

    final class com.google.android.exoplayer.util.SlidingPercentile.1 implements Comparator {
        com.google.android.exoplayer.util.SlidingPercentile.1() {
            super();
        }

        public int compare(Sample slidingPercentile$Sample0, Sample slidingPercentile$Sample1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }


    final class com.google.android.exoplayer.util.SlidingPercentile.2 implements Comparator {
        public int compare(Sample slidingPercentile$Sample0, Sample slidingPercentile$Sample1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((Sample)object0), ((Sample)object1));
        }
    }

}

