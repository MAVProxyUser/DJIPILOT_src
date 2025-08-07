package com.mapbox.mapboxsdk.offline;

public class OfflineRegionError {
    public @interface ErrorReason {
    }

    public static final String imV;
    public static final String imW;
    public static final String imX;
    public static final String imY;
    public static final String imZ;
    private final String message;
    private final String reason;

    private OfflineRegionError(String s, String s1) {
        this.reason = s;
        this.message = s1;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getMessage() {
    }

    public String getReason() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "OfflineRegionError{reason=\'" + this.reason + '\'' + ", message=\'" + this.message + '\'' + '}';
    }
}

