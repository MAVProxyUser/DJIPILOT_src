package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;

public final class AWSEnhancedCognitoIdentityProvider extends AWSAbstractCognitoIdentityProvider {
    public AWSEnhancedCognitoIdentityProvider(String s, String s1) {
    }

    public AWSEnhancedCognitoIdentityProvider(String s, String s1, ClientConfiguration clientConfiguration0) {
        this(s, s1, new AmazonCognitoIdentityClient(new AnonymousAWSCredentials(), clientConfiguration0));
    }

    public AWSEnhancedCognitoIdentityProvider(String s, String s1, AmazonCognitoIdentity amazonCognitoIdentity0) {
    }

    @Override  // com.amazonaws.auth.AWSAbstractCognitoIdentityProvider
    public String getProviderName() {
    }

    @Override  // com.amazonaws.auth.AWSAbstractCognitoIdentityProvider
    public String refresh() {
    }
}

