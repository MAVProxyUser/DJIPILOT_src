package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityResult;
import com.amazonaws.services.securitytoken.model.Credentials;
import java.util.Date;

public class WebIdentityFederationSessionCredentialsProvider implements AWSCredentialsProvider {
    public static final int DEFAULT_DURATION_SECONDS;
    public static final int DEFAULT_THRESHOLD_SECONDS;
    private int refreshThreshold;
    private final String roleArn;
    private final AWSSecurityTokenService securityTokenService;
    private AWSSessionCredentials sessionCredentials;
    private Date sessionCredentialsExpiration;
    private int sessionDuration;
    private String subjectFromWIF;
    private final String wifProvider;
    private final String wifToken;

    public WebIdentityFederationSessionCredentialsProvider(String s, String s1, String s2) {
    }

    public WebIdentityFederationSessionCredentialsProvider(String s, String s1, String s2, ClientConfiguration clientConfiguration0) {
    }

    public WebIdentityFederationSessionCredentialsProvider(String s, String s1, String s2, AWSSecurityTokenService aWSSecurityTokenService0) {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    public int getRefreshThreshold() {
        return this.refreshThreshold;
    }

    public int getSessionDuration() {
    }

    public String getSubjectFromWIF() {
    }

    private boolean needsNewSession() {
        return this.sessionCredentials == null ? true : this.sessionCredentialsExpiration.getTime() - System.currentTimeMillis() < ((long)(this.refreshThreshold * 1000));
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    public void setRefreshThreshold(int v) {
    }

    public void setSessionDuration(int v) {
    }

    private void startSession() {
        AssumeRoleWithWebIdentityRequest assumeRoleWithWebIdentityRequest0 = new AssumeRoleWithWebIdentityRequest().withWebIdentityToken(this.wifToken).withProviderId(this.wifProvider).withRoleArn(this.roleArn).withRoleSessionName("ProviderSession").withDurationSeconds(Integer.valueOf(this.sessionDuration));
        AssumeRoleWithWebIdentityResult assumeRoleWithWebIdentityResult0 = this.securityTokenService.assumeRoleWithWebIdentity(assumeRoleWithWebIdentityRequest0);
        Credentials credentials0 = assumeRoleWithWebIdentityResult0.getCredentials();
        this.subjectFromWIF = assumeRoleWithWebIdentityResult0.getSubjectFromWebIdentityToken();
        this.sessionCredentials = new BasicSessionCredentials(credentials0.getAccessKeyId(), credentials0.getSecretAccessKey(), credentials0.getSessionToken());
        this.sessionCredentialsExpiration = credentials0.getExpiration();
    }

    public WebIdentityFederationSessionCredentialsProvider withRefreshThreshold(int v) {
        this.setRefreshThreshold(v);
        return this;
    }

    public WebIdentityFederationSessionCredentialsProvider withSessionDuration(int v) {
    }
}

