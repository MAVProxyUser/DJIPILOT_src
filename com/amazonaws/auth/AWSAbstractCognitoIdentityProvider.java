package com.amazonaws.auth;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import java.util.List;
import java.util.Map;

public abstract class AWSAbstractCognitoIdentityProvider implements AWSCognitoIdentityProvider {
    private final String accountId;
    protected final AmazonCognitoIdentity cib;
    protected String identityId;
    private final String identityPoolId;
    protected List listeners;
    protected Map loginsMap;
    protected String token;

    public AWSAbstractCognitoIdentityProvider(String s, String s1) {
    }

    @Deprecated
    public AWSAbstractCognitoIdentityProvider(String s, String s1, ClientConfiguration clientConfiguration0) {
        this(s, s1, new AmazonCognitoIdentityClient(new AnonymousAWSCredentials(), clientConfiguration0));
    }

    public AWSAbstractCognitoIdentityProvider(String s, String s1, ClientConfiguration clientConfiguration0, Regions regions0) {
    }

    public AWSAbstractCognitoIdentityProvider(String s, String s1, Regions regions0) {
        this(s, s1, new ClientConfiguration(), regions0);
    }

    public AWSAbstractCognitoIdentityProvider(String s, String s1, AmazonCognitoIdentity amazonCognitoIdentity0) {
    }

    protected void appendUserAgent(AmazonWebServiceRequest amazonWebServiceRequest0, String s) {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public void clearListeners() {
    }

    public String getAccountId() {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public String getIdentityId() {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public Map getLogins() {
    }

    public abstract String getProviderName();

    @Override  // com.amazonaws.auth.AWSIdentityProvider
    public String getToken() {
    }

    protected String getUserAgent() {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public void identityChanged(String s) {
        if(this.identityId != null && (this.identityId.equals(s))) {
            return;
        }
        String s1 = this.identityId;
        this.identityId = s;
        for(Object object0: this.listeners) {
            ((IdentityChangedListener)object0).identityChanged(s1, this.identityId);
        }
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public boolean isAuthenticated() {
    }

    @Override  // com.amazonaws.auth.AWSIdentityProvider
    public String refresh() {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public void registerIdentityChangedListener(IdentityChangedListener identityChangedListener0) {
    }

    protected void setIdentityId(String s) {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public void setLogins(Map map0) {
    }

    protected void setToken(String s) {
    }

    @Override  // com.amazonaws.auth.AWSCognitoIdentityProvider
    public void unregisterIdentityChangedListener(IdentityChangedListener identityChangedListener0) {
    }

    protected void update(String s, String s1) {
    }
}

