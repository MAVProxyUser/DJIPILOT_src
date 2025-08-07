package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmsType extends Enum {
    public static final enum SmsType Bind;
    public static final enum SmsType FindPassword;
    public static final enum SmsType Register;
    private static final SmsType[] dpa;
    private String value;

    static {
    }

    private SmsType(String s, int v, String s1) {
    }

    public String value() {
    }

    public static SmsType valueOf(String s) {
        return (SmsType)Enum.valueOf(SmsType.class, s);
    }

    public static SmsType[] values() {
    }
}

