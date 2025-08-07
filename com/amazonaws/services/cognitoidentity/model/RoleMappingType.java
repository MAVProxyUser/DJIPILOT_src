package com.amazonaws.services.cognitoidentity.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RoleMappingType extends Enum {
    private static final RoleMappingType[] $VALUES;
    public static final enum RoleMappingType Rules;
    public static final enum RoleMappingType Token;
    private static final Map enumMap;
    private String value;

    static {
    }

    private RoleMappingType(String s, int v, String s1) {
    }

    public static RoleMappingType fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static RoleMappingType valueOf(String s) {
        return (RoleMappingType)Enum.valueOf(RoleMappingType.class, s);
    }

    public static RoleMappingType[] values() {
        return (RoleMappingType[])RoleMappingType.$VALUES.clone();
    }
}

