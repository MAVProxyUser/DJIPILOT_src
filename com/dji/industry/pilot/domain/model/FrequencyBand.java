package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FrequencyBand extends Enum {
    public static final enum FrequencyBand FrequencyBand2Dot4G;
    public static final enum FrequencyBand FrequencyBand5Dot7G;
    public static final enum FrequencyBand FrequencyBand5Dot8G;
    public static final enum FrequencyBand Unknown;
    private static final FrequencyBand[] dmD;
    private int value;

    static {
    }

    private FrequencyBand(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static FrequencyBand find(int v) {
    }

    public static FrequencyBand findByName(String s) {
    }

    public String getName() {
    }

    public int value() {
        return this.value;
    }

    public static FrequencyBand valueOf(String s) {
    }

    public static FrequencyBand[] values() {
    }
}

