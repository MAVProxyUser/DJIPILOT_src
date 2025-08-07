package com.amazonaws;

import java.util.Map;

public final class RequestClientOptions {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Marker extends Enum {
        private static final Marker[] $VALUES;
        public static final enum Marker USER_AGENT;

        static {
        }

        private Marker(String s, int v) {
            super(s, v);
        }

        public static Marker valueOf(String s) {
        }

        public static Marker[] values() {
            return (Marker[])Marker.$VALUES.clone();
        }
    }

    public static final int DEFAULT_STREAM_BUFFER_SIZE;
    private static final int STREAM_BUFFER_SHIFT_VAL;
    private final Map markers;

    @Deprecated
    public void addClientMarker(String s) {
        this.appendUserAgent(s);
    }

    public void appendUserAgent(String s) {
    }

    private String createUserAgentMarkerString(String s, String s1) {
    }

    public String getClientMarker() {
    }

    public String getClientMarker(Marker requestClientOptions$Marker0) {
    }

    public void putClientMarker(Marker requestClientOptions$Marker0, String s) {
        this.markers.put(requestClientOptions$Marker0, s);
    }
}

