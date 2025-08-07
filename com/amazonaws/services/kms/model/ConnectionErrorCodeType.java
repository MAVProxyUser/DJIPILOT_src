package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ConnectionErrorCodeType extends Enum {
    private static final ConnectionErrorCodeType[] $VALUES;
    public static final enum ConnectionErrorCodeType CLUSTER_NOT_FOUND;
    public static final enum ConnectionErrorCodeType INSUFFICIENT_CLOUDHSM_HSMS;
    public static final enum ConnectionErrorCodeType INTERNAL_ERROR;
    public static final enum ConnectionErrorCodeType INVALID_CREDENTIALS;
    public static final enum ConnectionErrorCodeType NETWORK_ERRORS;
    public static final enum ConnectionErrorCodeType SUBNET_NOT_FOUND;
    public static final enum ConnectionErrorCodeType USER_LOCKED_OUT;
    public static final enum ConnectionErrorCodeType USER_LOGGED_IN;
    public static final enum ConnectionErrorCodeType USER_NOT_FOUND;
    private static final Map enumMap;
    private String value;

    static {
    }

    private ConnectionErrorCodeType(String s, int v, String s1) {
    }

    public static ConnectionErrorCodeType fromValue(String s) {
        if(s != null && !s.isEmpty()) {
            if(ConnectionErrorCodeType.enumMap.containsKey(s)) {
                return (ConnectionErrorCodeType)ConnectionErrorCodeType.enumMap.get(s);
            }
            throw new IllegalArgumentException("Cannot create enum from " + s + " value!");
        }
        throw new IllegalArgumentException("Value cannot be null or empty!");
    }

    @Override
    public String toString() {
    }

    public static ConnectionErrorCodeType valueOf(String s) {
    }

    public static ConnectionErrorCodeType[] values() {
    }
}

