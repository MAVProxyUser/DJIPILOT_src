package com.google.firebase.installations.remote;

final class AutoValue_InstallationResponse extends InstallationResponse {
    static final class Builder extends com.google.firebase.installations.remote.InstallationResponse.Builder {
        private TokenResult authToken;
        private String fid;
        private String refreshToken;
        private ResponseCode responseCode;
        private String uri;

        Builder() {
        }

        private Builder(InstallationResponse installationResponse0) {
        }

        Builder(InstallationResponse installationResponse0, com.google.firebase.installations.remote.AutoValue_InstallationResponse.1 autoValue_InstallationResponse$10) {
        }

        @Override  // com.google.firebase.installations.remote.InstallationResponse$Builder
        public InstallationResponse build() {
        }

        @Override  // com.google.firebase.installations.remote.InstallationResponse$Builder
        public com.google.firebase.installations.remote.InstallationResponse.Builder setAuthToken(TokenResult tokenResult0) {
        }

        @Override  // com.google.firebase.installations.remote.InstallationResponse$Builder
        public com.google.firebase.installations.remote.InstallationResponse.Builder setFid(String s) {
        }

        @Override  // com.google.firebase.installations.remote.InstallationResponse$Builder
        public com.google.firebase.installations.remote.InstallationResponse.Builder setRefreshToken(String s) {
        }

        @Override  // com.google.firebase.installations.remote.InstallationResponse$Builder
        public com.google.firebase.installations.remote.InstallationResponse.Builder setResponseCode(ResponseCode installationResponse$ResponseCode0) {
        }

        @Override  // com.google.firebase.installations.remote.InstallationResponse$Builder
        public com.google.firebase.installations.remote.InstallationResponse.Builder setUri(String s) {
        }
    }

    private final TokenResult authToken;
    private final String fid;
    private final String refreshToken;
    private final ResponseCode responseCode;
    private final String uri;

    private AutoValue_InstallationResponse(String s, String s1, String s2, TokenResult tokenResult0, ResponseCode installationResponse$ResponseCode0) {
    }

    AutoValue_InstallationResponse(String s, String s1, String s2, TokenResult tokenResult0, ResponseCode installationResponse$ResponseCode0, com.google.firebase.installations.remote.AutoValue_InstallationResponse.1 autoValue_InstallationResponse$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.installations.remote.InstallationResponse
    public TokenResult getAuthToken() {
    }

    @Override  // com.google.firebase.installations.remote.InstallationResponse
    public String getFid() {
        return this.fid;
    }

    @Override  // com.google.firebase.installations.remote.InstallationResponse
    public String getRefreshToken() {
    }

    @Override  // com.google.firebase.installations.remote.InstallationResponse
    public ResponseCode getResponseCode() {
    }

    @Override  // com.google.firebase.installations.remote.InstallationResponse
    public String getUri() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.uri == null ? 0 : this.uri.hashCode();
        int v2 = this.fid == null ? 0 : this.fid.hashCode();
        int v3 = this.refreshToken == null ? 0 : this.refreshToken.hashCode();
        int v4 = this.authToken == null ? 0 : this.authToken.hashCode();
        ResponseCode installationResponse$ResponseCode0 = this.responseCode;
        if(installationResponse$ResponseCode0 != null) {
            v = installationResponse$ResponseCode0.hashCode();
        }
        return ((((v1 ^ 1000003) * 1000003 ^ v2) * 1000003 ^ v3) * 1000003 ^ v4) * 1000003 ^ v;
    }

    @Override  // com.google.firebase.installations.remote.InstallationResponse
    public com.google.firebase.installations.remote.InstallationResponse.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.installations.remote.AutoValue_InstallationResponse.1 {
    }

}

