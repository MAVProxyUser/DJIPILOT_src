package com.google.android.exoplayer.extractor.ts;

public final class PtsTimestampAdjuster {
    public static final long DO_NOT_OFFSET;
    private static final long MAX_PTS_PLUS_ONE;
    private final long firstSampleTimestampUs;
    private volatile long lastPts;
    private long timestampOffsetUs;

    public PtsTimestampAdjuster(long v) {
        this.firstSampleTimestampUs = v;
        this.lastPts = 0x8000000000000000L;
    }

    public long adjustTimestamp(long v) {
    }

    public boolean isInitialized() {
    }

    public static long ptsToUs(long v) {
    }

    public void reset() {
        this.lastPts = 0x8000000000000000L;
    }

    public static long usToPts(long v) {
    }
}

