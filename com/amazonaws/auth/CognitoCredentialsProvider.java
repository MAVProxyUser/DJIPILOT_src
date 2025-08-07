package com.amazonaws.auth;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityResult;
import com.amazonaws.services.cognitoidentity.model.ResourceNotFoundException;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class CognitoCredentialsProvider implements AWSCredentialsProvider {
    public static final int DEFAULT_DURATION_SECONDS;
    public static final int DEFAULT_THRESHOLD_SECONDS;
    protected String authRoleArn;
    private AmazonCognitoIdentity cib;
    protected final ReentrantReadWriteLock credentialsLock;
    protected String customRoleArn;
    private final AWSCognitoIdentityProvider identityProvider;
    private static final Log log;
    protected int refreshThreshold;
    private final String region;
    protected AWSSecurityTokenService securityTokenService;
    protected AWSSessionCredentials sessionCredentials;
    protected Date sessionCredentialsExpiration;
    protected int sessionDuration;
    protected String token;
    protected String unauthRoleArn;
    protected final boolean useEnhancedFlow;

    static {
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, Regions regions0) {
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, Regions regions0, ClientConfiguration clientConfiguration0) {
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, AmazonCognitoIdentityClient amazonCognitoIdentityClient0) {
        this.cib = amazonCognitoIdentityClient0;
        this.region = amazonCognitoIdentityClient0.getRegions().getName();
        this.identityProvider = aWSCognitoIdentityProvider0;
        this.unauthRoleArn = null;
        this.authRoleArn = null;
        this.securityTokenService = null;
        this.sessionDuration = 3600;
        this.refreshThreshold = 500;
        this.useEnhancedFlow = true;
        this.credentialsLock = new ReentrantReadWriteLock(true);
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, String s, String s1) {
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, String s, String s1, AWSSecurityTokenService aWSSecurityTokenService0) {
    }

    public CognitoCredentialsProvider(AWSConfiguration aWSConfiguration0) {
        this(null, CognitoCredentialsProvider.getIdentityPoolId(aWSConfiguration0), null, null, CognitoCredentialsProvider.getRegions(aWSConfiguration0), CognitoCredentialsProvider.getClientConfiguration(aWSConfiguration0));
    }

    public CognitoCredentialsProvider(String s, Regions regions0) {
    }

    public CognitoCredentialsProvider(String s, Regions regions0, ClientConfiguration clientConfiguration0) {
    }

    public CognitoCredentialsProvider(String s, String s1, String s2, String s3, Regions regions0) {
    }

    public CognitoCredentialsProvider(String s, String s1, String s2, String s3, Regions regions0, ClientConfiguration clientConfiguration0) {
    }

    public CognitoCredentialsProvider(String s, String s1, String s2, String s3, AmazonCognitoIdentityClient amazonCognitoIdentityClient0, AWSSecurityTokenService aWSSecurityTokenService0) {
    }

    private void appendUserAgent(AmazonWebServiceRequest amazonWebServiceRequest0, String s) {
    }

    public void clear() {
    }

    public void clearCredentials() {
    }

    private static AmazonCognitoIdentityClient createIdentityClient(ClientConfiguration clientConfiguration0, Regions regions0) {
    }

    private static ClientConfiguration getClientConfiguration(AWSConfiguration aWSConfiguration0) {
        ClientConfiguration clientConfiguration0 = new ClientConfiguration();
        clientConfiguration0.setUserAgent(aWSConfiguration0.getUserAgent());
        return clientConfiguration0;
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    public AWSSessionCredentials getCredentials() {
    }

    public String getCustomRoleArn() {
    }

    public String getIdentityId() {
    }

    private static String getIdentityPoolId(AWSConfiguration aWSConfiguration0) {
    }

    public String getIdentityPoolId() {
    }

    public AWSIdentityProvider getIdentityProvider() {
    }

    public Map getLogins() {
        return this.identityProvider.getLogins();
    }

    protected String getLoginsKey() {
    }

    public int getRefreshThreshold() {
        return this.refreshThreshold;
    }

    private static Regions getRegions(AWSConfiguration aWSConfiguration0) {
    }

    public Date getSessionCredentitalsExpiration() {
        this.credentialsLock.readLock().lock();
        Date date0 = this.sessionCredentialsExpiration;
        this.credentialsLock.readLock().unlock();
        return date0;
    }

    public int getSessionDuration() {
        return this.sessionDuration;
    }

    public String getToken() {
    }

    protected String getUserAgent() {
    }

    protected boolean needsNewSession() {
    }

    private void populateCredentialsWithCognito(String s) {
    }

    private void populateCredentialsWithSts(String s) {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    public void registerIdentityChangedListener(IdentityChangedListener identityChangedListener0) {
    }

    private GetCredentialsForIdentityResult retryGetCredentialsForIdentity() {
    }

    private String retryRefresh() {
    }

    public void setCustomRoleArn(String s) {
        this.customRoleArn = s;
    }

    protected void setIdentityId(String s) {
        this.identityProvider.identityChanged(s);
    }

    public void setLogins(Map map0) {
    }

    public void setRefreshThreshold(int v) {
        this.refreshThreshold = v;
    }

    public void setSessionCredentialsExpiration(Date date0) {
    }

    public void setSessionDuration(int v) {
    }

    protected void startSession() {
        try {
            this.token = this.identityProvider.refresh();
        }
        catch(ResourceNotFoundException unused_ex) {
            this.token = this.retryRefresh();
        }
        catch(AmazonServiceException amazonServiceException0) {
            if(amazonServiceException0.getErrorCode().equals("ValidationException")) {
                this.token = this.retryRefresh();
                goto label_10;
            }
            throw amazonServiceException0;
        }
    label_10:
        if(this.useEnhancedFlow) {
            this.populateCredentialsWithCognito(this.token);
            return;
        }
        this.populateCredentialsWithSts(this.token);
    }

    public void unregisterIdentityChangedListener(IdentityChangedListener identityChangedListener0) {
        this.identityProvider.unregisterIdentityChangedListener(identityChangedListener0);
    }

    public AWSCredentialsProvider withLogins(Map map0) {
    }

    public CognitoCredentialsProvider withRefreshThreshold(int v) {
    }

    public CognitoCredentialsProvider withSessionDuration(int v) {
    }
}

