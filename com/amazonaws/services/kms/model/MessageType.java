package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MessageType extends Enum {
    private static final MessageType[] $VALUES;
    public static final enum MessageType DIGEST;
    public static final enum MessageType RAW;
    private static final Map enumMap;
    private String value;

    static {
    }

    private MessageType(String s, int v, String s1) {
    }

    public static MessageType fromValue(String s) {
        if(s != null && !s.isEmpty()) {
            if(MessageType.enumMap.containsKey(s)) {
                return (MessageType)MessageType.enumMap.get(s);
            }
            throw new IllegalArgumentException("Cannot create enum from " + s + " value!");
        }
        throw new IllegalArgumentException("Value cannot be null or empty!");
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static MessageType valueOf(String s) {
    }

    public static MessageType[] values() {
        return (MessageType[])MessageType.$VALUES.clone();
    }
}

