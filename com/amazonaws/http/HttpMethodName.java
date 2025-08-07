package com.amazonaws.http;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HttpMethodName extends Enum {
    private static final HttpMethodName[] $VALUES;
    public static final enum HttpMethodName DELETE;
    public static final enum HttpMethodName GET;
    public static final enum HttpMethodName HEAD;
    public static final enum HttpMethodName PATCH;
    public static final enum HttpMethodName POST;
    public static final enum HttpMethodName PUT;

    static {
    }

    private HttpMethodName(String s, int v) {
        super(s, v);
    }

    public static HttpMethodName valueOf(String s) {
    }

    public static HttpMethodName[] values() {
    }
}

