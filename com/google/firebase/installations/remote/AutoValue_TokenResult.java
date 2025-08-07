package com.google.firebase.installations.remote;

final class AutoValue_TokenResult extends TokenResult {
    static final class Builder extends com.google.firebase.installations.remote.TokenResult.Builder {
        private ResponseCode responseCode;
        private String token;
        private Long tokenExpirationTimestamp;

        Builder() {
        }

        private Builder(TokenResult tokenResult0) {
        }

        Builder(TokenResult tokenResult0, com.google.firebase.installations.remote.AutoValue_TokenResult.1 autoValue_TokenResult$10) {
            this(tokenResult0);
        }

        @Override  // com.google.firebase.installations.remote.TokenResult$Builder
        public TokenResult build() {
            String s = this.tokenExpirationTimestamp == null ? " tokenExpirationTimestamp" : "";
            if(s.isEmpty()) {
                return new AutoValue_TokenResult(this.token, ((long)this.tokenExpirationTimestamp), this.responseCode, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.installations.remote.TokenResult$Builder
        public com.google.firebase.installations.remote.TokenResult.Builder setResponseCode(ResponseCode tokenResult$ResponseCode0) {
        }

        @Override  // com.google.firebase.installations.remote.TokenResult$Builder
        public com.google.firebase.installations.remote.TokenResult.Builder setToken(String s) {
        }

        @Override  // com.google.firebase.installations.remote.TokenResult$Builder
        public com.google.firebase.installations.remote.TokenResult.Builder setTokenExpirationTimestamp(long v) {
        }
    }

    private final ResponseCode responseCode;
    private final String token;
    private final long tokenExpirationTimestamp;

    private AutoValue_TokenResult(String s, long v, ResponseCode tokenResult$ResponseCode0) {
    }

    AutoValue_TokenResult(String s, long v, ResponseCode tokenResult$ResponseCode0, com.google.firebase.installations.remote.AutoValue_TokenResult.1 autoValue_TokenResult$10) {
        this(s, v, tokenResult$ResponseCode0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.installations.remote.TokenResult
    public ResponseCode getResponseCode() {
    }

    @Override  // com.google.firebase.installations.remote.TokenResult
    public String getToken() {
        return this.token;
    }

    @Override  // com.google.firebase.installations.remote.TokenResult
    public long getTokenExpirationTimestamp() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.installations.remote.TokenResult
    public com.google.firebase.installations.remote.TokenResult.Builder toBuilder() {
    }

    @Override
    public String toString() {
        return "TokenResult{token=" + this.token + ", tokenExpirationTimestamp=" + this.tokenExpirationTimestamp + ", responseCode=" + this.responseCode + "}";
    }

    class com.google.firebase.installations.remote.AutoValue_TokenResult.1 {
    }

}

