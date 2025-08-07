package com.google.firebase.installations.remote;

public abstract class InstallationResponse {
    public static abstract class Builder {
        public abstract InstallationResponse build();

        public abstract Builder setAuthToken(TokenResult arg1);

        public abstract Builder setFid(String arg1);

        public abstract Builder setRefreshToken(String arg1);

        public abstract Builder setResponseCode(ResponseCode arg1);

        public abstract Builder setUri(String arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ResponseCode extends Enum {
        private static final ResponseCode[] $VALUES;
        public static final enum ResponseCode BAD_CONFIG;
        public static final enum ResponseCode OK;

        static {
            ResponseCode.OK = new ResponseCode("OK", 0);
            ResponseCode.BAD_CONFIG = new ResponseCode("BAD_CONFIG", 1);
            ResponseCode.$VALUES = new ResponseCode[]{ResponseCode.OK, ResponseCode.BAD_CONFIG};
        }

        private ResponseCode(String s, int v) {
        }

        public static ResponseCode valueOf(String s) {
        }

        public static ResponseCode[] values() {
        }
    }

    public static Builder builder() {
        return new com.google.firebase.installations.remote.AutoValue_InstallationResponse.Builder();
    }

    public abstract TokenResult getAuthToken();

    public abstract String getFid();

    public abstract String getRefreshToken();

    public abstract ResponseCode getResponseCode();

    public abstract String getUri();

    public abstract Builder toBuilder();
}

