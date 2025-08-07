package com.amazonaws.services.s3.model;

import java.util.List;
import java.util.regex.Pattern;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Region extends Enum {
    private static final Region[] $VALUES;
    public static final enum Region AP_HongKong;
    public static final enum Region AP_Mumbai;
    public static final enum Region AP_Seoul;
    public static final enum Region AP_Singapore;
    public static final enum Region AP_Sydney;
    public static final enum Region AP_Tokyo;
    public static final enum Region CA_Montreal;
    public static final enum Region CN_Beijing;
    public static final enum Region CN_Ningxia;
    public static final enum Region EU_Frankfurt;
    public static final enum Region EU_Ireland;
    public static final enum Region EU_London;
    public static final enum Region EU_Paris;
    public static final enum Region EU_Stockholm;
    public static final enum Region ME_Bahrain;
    public static final Pattern S3_REGIONAL_ENDPOINT_PATTERN;
    public static final enum Region SA_SaoPaulo;
    public static final enum Region US_East_2;
    public static final enum Region US_GovCloud;
    public static final enum Region US_Gov_East_1;
    public static final enum Region US_Standard;
    public static final enum Region US_West;
    public static final enum Region US_West_2;
    private final List regionIds;

    static {
    }

    private Region(String s, int v, String[] arr_s) {
    }

    public static Region fromValue(String s) throws IllegalArgumentException {
        if(s != null && !s.equals("US") && !s.equals("us-east-1")) {
            Region[] arr_region = Region.values();
            for(int v = 0; v < arr_region.length; ++v) {
                Region region0 = arr_region[v];
                if(region0.regionIds != null && (region0.regionIds.contains(s))) {
                    return region0;
                }
            }
            throw new IllegalArgumentException("Cannot create enum from " + s + " value!");
        }
        return Region.US_Standard;
    }

    public String getFirstRegionId() {
    }

    private String getFirstRegionId0() {
    }

    public com.amazonaws.regions.Region toAWSRegion() {
    }

    @Override
    public String toString() {
        return this.getFirstRegionId0();
    }

    public static Region valueOf(String s) {
        return (Region)Enum.valueOf(Region.class, s);
    }

    public static Region[] values() {
    }
}

