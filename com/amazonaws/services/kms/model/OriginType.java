package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OriginType extends Enum {
    private static final OriginType[] $VALUES;
    public static final enum OriginType AWS_CLOUDHSM;
    public static final enum OriginType AWS_KMS;
    public static final enum OriginType EXTERNAL;
    private static final Map enumMap;
    private String value;

    static {
        OriginType.AWS_KMS = new OriginType("AWS_KMS", 0, "AWS_KMS");
        OriginType.EXTERNAL = new OriginType("EXTERNAL", 1, "EXTERNAL");
        OriginType.AWS_CLOUDHSM = new OriginType("AWS_CLOUDHSM", 2, "AWS_CLOUDHSM");
        OriginType.$VALUES = new OriginType[]{OriginType.AWS_KMS, OriginType.EXTERNAL, OriginType.AWS_CLOUDHSM};
        OriginType.enumMap = new HashMap();
        OriginType.enumMap.put("AWS_KMS", OriginType.AWS_KMS);
        OriginType.enumMap.put("EXTERNAL", OriginType.EXTERNAL);
        OriginType.enumMap.put("AWS_CLOUDHSM", OriginType.AWS_CLOUDHSM);
    }

    private OriginType(String s, int v, String s1) {
    }

    public static OriginType fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static OriginType valueOf(String s) {
    }

    public static OriginType[] values() {
    }
}

