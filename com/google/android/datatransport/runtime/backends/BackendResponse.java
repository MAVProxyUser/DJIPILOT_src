package com.google.android.datatransport.runtime.backends;

public abstract class BackendResponse {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        private static final Status[] $VALUES;
        public static final enum Status FATAL_ERROR;
        public static final enum Status OK;
        public static final enum Status TRANSIENT_ERROR;

        static {
            Status.OK = new Status("OK", 0);
            Status.TRANSIENT_ERROR = new Status("TRANSIENT_ERROR", 1);
            Status.FATAL_ERROR = new Status("FATAL_ERROR", 2);
            Status.$VALUES = new Status[]{Status.OK, Status.TRANSIENT_ERROR, Status.FATAL_ERROR};
        }

        private Status(String s, int v) {
            super(s, v);
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    public static BackendResponse fatalError() {
    }

    public abstract long getNextRequestWaitMillis();

    public abstract Status getStatus();

    public static BackendResponse ok(long v) {
    }

    public static BackendResponse transientError() {
    }
}

