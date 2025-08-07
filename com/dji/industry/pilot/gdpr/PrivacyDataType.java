package com.dji.industry.pilot.gdpr;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PrivacyDataType extends Enum {
    public static final enum PrivacyDataType ACTIVE_DEVICE_INFO;
    public static final enum PrivacyDataType DEVICE_ACCURATE_GPS;
    public static final enum PrivacyDataType DEVICE_INFORMATION;
    public static final enum PrivacyDataType DEVICE_UTMISS;
    public static final enum PrivacyDataType ESTIMATED_LOCATION;
    public static final enum PrivacyDataType MOBILE_ACCURATE_GPS;
    public static final enum PrivacyDataType PRODUCT_IMPROVEMENT;
    public static final enum PrivacyDataType UNKNOWN;
    private static final PrivacyDataType[] eDL;
    private int value;

    static {
        PrivacyDataType.ESTIMATED_LOCATION = new PrivacyDataType("ESTIMATED_LOCATION", 0, 0);
        PrivacyDataType.MOBILE_ACCURATE_GPS = new PrivacyDataType("MOBILE_ACCURATE_GPS", 1, 1);
        PrivacyDataType.DEVICE_ACCURATE_GPS = new PrivacyDataType("DEVICE_ACCURATE_GPS", 2, 2);
        PrivacyDataType.DEVICE_INFORMATION = new PrivacyDataType("DEVICE_INFORMATION", 3, 3);
        PrivacyDataType.PRODUCT_IMPROVEMENT = new PrivacyDataType("PRODUCT_IMPROVEMENT", 4, 4);
        PrivacyDataType.ACTIVE_DEVICE_INFO = new PrivacyDataType("ACTIVE_DEVICE_INFO", 5, 5);
        PrivacyDataType.DEVICE_UTMISS = new PrivacyDataType("DEVICE_UTMISS", 6, 6);
        PrivacyDataType.UNKNOWN = new PrivacyDataType("UNKNOWN", 7, 100);
        PrivacyDataType.eDL = new PrivacyDataType[]{PrivacyDataType.ESTIMATED_LOCATION, PrivacyDataType.MOBILE_ACCURATE_GPS, PrivacyDataType.DEVICE_ACCURATE_GPS, PrivacyDataType.DEVICE_INFORMATION, PrivacyDataType.PRODUCT_IMPROVEMENT, PrivacyDataType.ACTIVE_DEVICE_INFO, PrivacyDataType.DEVICE_UTMISS, PrivacyDataType.UNKNOWN};
    }

    private PrivacyDataType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static PrivacyDataType find(int v) {
    }

    public int getValue() {
    }

    public static PrivacyDataType valueOf(String s) {
        return (PrivacyDataType)Enum.valueOf(PrivacyDataType.class, s);
    }

    public static PrivacyDataType[] values() {
    }
}

