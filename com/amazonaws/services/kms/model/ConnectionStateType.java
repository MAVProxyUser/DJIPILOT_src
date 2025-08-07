package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ConnectionStateType extends Enum {
    private static final ConnectionStateType[] $VALUES;
    public static final enum ConnectionStateType CONNECTED;
    public static final enum ConnectionStateType CONNECTING;
    public static final enum ConnectionStateType DISCONNECTED;
    public static final enum ConnectionStateType DISCONNECTING;
    public static final enum ConnectionStateType FAILED;
    private static final Map enumMap;
    private String value;

    static {
    }

    private ConnectionStateType(String s, int v, String s1) {
    }

    public static ConnectionStateType fromValue(String s) {
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static ConnectionStateType valueOf(String s) {
        return (ConnectionStateType)Enum.valueOf(ConnectionStateType.class, s);
    }

    public static ConnectionStateType[] values() {
    }
}

