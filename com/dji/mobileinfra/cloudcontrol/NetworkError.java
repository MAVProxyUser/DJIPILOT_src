package com.dji.mobileinfra.cloudcontrol;

public class NetworkError extends Exception {
    private final int a;
    private final String b;
    private static final long serialVersionUID;

    public NetworkError(int v, String s) {
    }

    public String getError() {
        return this.b;
    }

    @Override
    public String getMessage() {
        return "NetworkError(statusCode=" + this.a + ", error=" + this.b + ")";
    }

    public int getStatusCode() {
        return this.a;
    }
}

