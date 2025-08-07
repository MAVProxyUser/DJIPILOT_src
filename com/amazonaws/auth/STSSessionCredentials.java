package com.amazonaws.auth;

import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.model.Credentials;

public class STSSessionCredentials implements AWSRefreshableSessionCredentials {
    public static final int DEFAULT_DURATION_SECONDS;
    private final AWSSecurityTokenService securityTokenService;
    private Credentials sessionCredentials;
    private final int sessionDurationSeconds;

    public STSSessionCredentials(AWSCredentials aWSCredentials0) {
    }

    public STSSessionCredentials(AWSCredentials aWSCredentials0, int v) {
    }

    public STSSessionCredentials(AWSSecurityTokenService aWSSecurityTokenService0) {
    }

    public STSSessionCredentials(AWSSecurityTokenService aWSSecurityTokenService0, int v) {
        this.securityTokenService = aWSSecurityTokenService0;
        this.sessionDurationSeconds = v;
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSAccessKeyId() {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSSecretKey() {
    }

    public AWSSessionCredentials getImmutableCredentials() {
    }

    private Credentials getSessionCredentials() {
    }

    @Override  // com.amazonaws.auth.AWSSessionCredentials
    public String getSessionToken() {
        String s;
        synchronized(this) {
            s = this.getSessionCredentials().getSessionToken();
        }
        return s;
    }

    private boolean needsNewSession() {
    }

    @Override  // com.amazonaws.auth.AWSRefreshableSessionCredentials
    public void refreshCredentials() {
    }
}

