package com.amazonaws.services.cognitoidentity.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ErrorCode extends Enum {
    private static final ErrorCode[] $VALUES;
    public static final enum ErrorCode AccessDenied;
    public static final enum ErrorCode InternalServerError;
    private static final Map enumMap;
    private String value;

    static {
    }

    private ErrorCode(String s, int v, String s1) {
    }

    public static ErrorCode fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static ErrorCode valueOf(String s) {
    }

    public static ErrorCode[] values() {
        return (ErrorCode[])ErrorCode.$VALUES.clone();
    }
}

