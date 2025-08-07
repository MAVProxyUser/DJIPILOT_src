package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.AssumeRoleRequest;
import com.amazonaws.services.securitytoken.model.Credentials;
import java.util.Date;

public class STSAssumeRoleSessionCredentialsProvider implements AWSCredentialsProvider {
    public static final int DEFAULT_DURATION_SECONDS;
    private static final int EXPIRY_TIME_MILLIS;
    private String roleArn;
    private String roleSessionName;
    private final AWSSecurityTokenService securityTokenService;
    private AWSSessionCredentials sessionCredentials;
    private Date sessionCredentialsExpiration;

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentials aWSCredentials0, String s, String s1) {
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentials aWSCredentials0, String s, String s1, ClientConfiguration clientConfiguration0) {
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider0, String s, String s1) {
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider0, String s, String s1, ClientConfiguration clientConfiguration0) {
    }

    public STSAssumeRoleSessionCredentialsProvider(String s, String s1) {
        this.roleArn = s;
        this.roleSessionName = s1;
        this.securityTokenService = new AWSSecurityTokenServiceClient();
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        if(this.needsNewSession()) {
            this.startSession();
        }
        return this.sessionCredentials;
    }

    private boolean needsNewSession() {
        return this.sessionCredentials == null ? true : this.sessionCredentialsExpiration.getTime() - System.currentTimeMillis() < 60000L;
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    public void setSTSClientEndpoint(String s) {
        this.securityTokenService.setEndpoint(s);
        this.sessionCredentials = null;
    }

    private void startSession() {
        AssumeRoleRequest assumeRoleRequest0 = new AssumeRoleRequest().withRoleArn(this.roleArn).withDurationSeconds(Integer.valueOf(900)).withRoleSessionName(this.roleSessionName);
        Credentials credentials0 = this.securityTokenService.assumeRole(assumeRoleRequest0).getCredentials();
        this.sessionCredentials = new BasicSessionCredentials(credentials0.getAccessKeyId(), credentials0.getSecretAccessKey(), credentials0.getSessionToken());
        this.sessionCredentialsExpiration = credentials0.getExpiration();
    }
}

