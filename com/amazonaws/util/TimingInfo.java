package com.amazonaws.util;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class TimingInfo {
    private static final double TIME_CONVERSION;
    static final int UNKNOWN;
    private Long endTimeNano;
    private final Long startEpochTimeMilli;
    private final long startTimeNano;

    protected TimingInfo(Long long0, long v, Long long1) {
    }

    public void addSubMeasurement(String s, TimingInfo timingInfo0) {
    }

    public static double durationMilliOf(long v, long v1) {
        return ((double)TimeUnit.NANOSECONDS.toMicros(v1 - v)) / 1000.0;
    }

    public TimingInfo endTiming() {
    }

    public Map getAllCounters() {
    }

    public List getAllSubMeasurements(String s) {
    }

    public Number getCounter(String s) {
    }

    @Deprecated
    public final long getElapsedTimeMillis() {
        Double double0 = this.getTimeTakenMillisIfKnown();
        return double0 == null ? -1L : double0.longValue();
    }

    @Deprecated
    public final long getEndEpochTimeMilli() {
        Long long0 = this.getEndEpochTimeMilliIfKnown();
        return long0 == null ? -1L : ((long)long0);
    }

    public final Long getEndEpochTimeMilliIfKnown() {
    }

    public final long getEndTime() {
    }

    public final long getEndTimeNano() {
    }

    public final Long getEndTimeNanoIfKnown() {
    }

    public TimingInfo getLastSubMeasurement(String s) {
    }

    @Deprecated
    public final long getStartEpochTimeMilli() {
        Long long0 = this.getStartEpochTimeMilliIfKnown();
        return long0 == null ? -1L : ((long)long0);
    }

    public final Long getStartEpochTimeMilliIfKnown() {
        return this.startEpochTimeMilli;
    }

    public final long getStartTime() {
    }

    public final long getStartTimeNano() {
    }

    public TimingInfo getSubMeasurement(String s) {
    }

    public TimingInfo getSubMeasurement(String s, int v) {
    }

    public Map getSubMeasurementsByName() {
    }

    public final double getTimeTakenMillis() {
    }

    public final Double getTimeTakenMillisIfKnown() {
    }

    public void incrementCounter(String s) {
    }

    public final boolean isEndTimeKnown() {
    }

    public final boolean isStartEpochTimeMilliKnown() {
        return this.startEpochTimeMilli != null;
    }

    public static TimingInfo newTimingInfoFullSupport(long v, long v1) {
    }

    public static TimingInfo newTimingInfoFullSupport(long v, long v1, long v2) {
    }

    public void setCounter(String s, long v) {
    }

    @Deprecated
    public void setEndTime(long v) {
        this.endTimeNano = TimeUnit.MILLISECONDS.toNanos(v);
    }

    public void setEndTimeNano(long v) {
    }

    public static TimingInfo startTiming() {
    }

    public static TimingInfo startTimingFullSupport() {
        return new TimingInfoFullSupport(System.currentTimeMillis(), System.nanoTime(), null);
    }

    public static TimingInfo startTimingFullSupport(long v) {
    }

    @Override
    public final String toString() {
    }

    public static TimingInfo unmodifiableTimingInfo(long v, long v1, Long long0) {
    }

    public static TimingInfo unmodifiableTimingInfo(long v, Long long0) {
    }
}

