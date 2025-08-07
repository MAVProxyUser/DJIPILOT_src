package com.alibaba.sdk.android.oss.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HttpMethod extends Enum {
    public static final enum HttpMethod DELETE;
    public static final enum HttpMethod GET;
    public static final enum HttpMethod HEAD;
    public static final enum HttpMethod OPTIONS;
    public static final enum HttpMethod POST;
    public static final enum HttpMethod PUT;
    private static final HttpMethod[] bld;

    static {
    }

    private HttpMethod(String s, int v) {
    }

    public static HttpMethod valueOf(String s) {
        return (HttpMethod)Enum.valueOf(HttpMethod.class, s);
    }

    public static HttpMethod[] values() {
    }
}

