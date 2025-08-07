package com.amazonaws;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HttpMethod extends Enum {
    private static final HttpMethod[] $VALUES;
    public static final enum HttpMethod DELETE;
    public static final enum HttpMethod GET;
    public static final enum HttpMethod HEAD;
    public static final enum HttpMethod PATCH;
    public static final enum HttpMethod POST;
    public static final enum HttpMethod PUT;

    static {
    }

    private HttpMethod(String s, int v) {
    }

    public static HttpMethod valueOf(String s) {
    }

    public static HttpMethod[] values() {
        return (HttpMethod[])HttpMethod.$VALUES.clone();
    }
}

