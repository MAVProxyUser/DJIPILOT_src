package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;

public class AWSBasicCognitoIdentityProvider extends AWSAbstractCognitoIdentityProvider {
    public AWSBasicCognitoIdentityProvider(String s, String s1) {
    }

    public AWSBasicCognitoIdentityProvider(String s, String s1, ClientConfiguration clientConfiguration0) {
        this(s, s1, new AmazonCognitoIdentityClient(new AnonymousAWSCredentials(), clientConfiguration0));
    }

    public AWSBasicCognitoIdentityProvider(String s, String s1, AmazonCognitoIdentity amazonCognitoIdentity0) {
    }

    @Override  // com.amazonaws.auth.AWSAbstractCognitoIdentityProvider
    public String getProviderName() {
        return "Cognito";
    }

    @Override  // com.amazonaws.auth.AWSAbstractCognitoIdentityProvider
    public String refresh() {
    }
}

