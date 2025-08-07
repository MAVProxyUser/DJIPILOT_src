package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import java.util.Date;

public class STSSessionCredentialsProvider implements AWSCredentialsProvider {
    public static final int DEFAULT_DURATION_SECONDS;
    private final AWSSecurityTokenService securityTokenService;
    private AWSSessionCredentials sessionCredentials;
    private Date sessionCredentialsExpiration;

    public STSSessionCredentialsProvider(AWSCredentials aWSCredentials0) {
    }

    public STSSessionCredentialsProvider(AWSCredentials aWSCredentials0, ClientConfiguration clientConfiguration0) {
    }

    public STSSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider0) {
        this.securityTokenService = new AWSSecurityTokenServiceClient(aWSCredentialsProvider0);
    }

    public STSSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0) {
        this.securityTokenService = new AWSSecurityTokenServiceClient(aWSCredentialsProvider0, clientConfiguration0);
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    private boolean needsNewSession() {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    public void setSTSClientEndpoint(String s) {
    }

    private void startSession() {
    }
}

