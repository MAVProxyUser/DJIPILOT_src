package com.google.firebase.installations.remote;

public abstract class TokenResult {
    public static abstract class Builder {
        public abstract TokenResult build();

        public abstract Builder setResponseCode(ResponseCode arg1);

        public abstract Builder setToken(String arg1);

        public abstract Builder setTokenExpirationTimestamp(long arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ResponseCode extends Enum {
        private static final ResponseCode[] $VALUES;
        public static final enum ResponseCode AUTH_ERROR;
        public static final enum ResponseCode BAD_CONFIG;
        public static final enum ResponseCode OK;

        static {
        }

        private ResponseCode(String s, int v) {
        }

        public static ResponseCode valueOf(String s) {
        }

        public static ResponseCode[] values() {
        }
    }

    public static Builder builder() {
    }

    public abstract ResponseCode getResponseCode();

    public abstract String getToken();

    public abstract long getTokenExpirationTimestamp();

    public abstract Builder toBuilder();
}

