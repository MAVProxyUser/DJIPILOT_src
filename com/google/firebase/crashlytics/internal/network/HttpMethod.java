package com.google.firebase.crashlytics.internal.network;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HttpMethod extends Enum {
    private static final HttpMethod[] $VALUES;
    public static final enum HttpMethod DELETE;
    public static final enum HttpMethod GET;
    public static final enum HttpMethod POST;
    public static final enum HttpMethod PUT;

    static {
        HttpMethod.GET = new HttpMethod("GET", 0);
        HttpMethod.POST = new HttpMethod("POST", 1);
        HttpMethod.PUT = new HttpMethod("PUT", 2);
        HttpMethod.DELETE = new HttpMethod("DELETE", 3);
        HttpMethod.$VALUES = new HttpMethod[]{HttpMethod.GET, HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE};
    }

    private HttpMethod(String s, int v) {
        super(s, v);
    }

    public static HttpMethod valueOf(String s) {
    }

    public static HttpMethod[] values() {
    }
}

