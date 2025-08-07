package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;

public abstract class AWSAbstractCognitoDeveloperIdentityProvider extends AWSAbstractCognitoIdentityProvider {
    public AWSAbstractCognitoDeveloperIdentityProvider(String s, String s1) {
    }

    public AWSAbstractCognitoDeveloperIdentityProvider(String s, String s1, ClientConfiguration clientConfiguration0) {
    }

    public AWSAbstractCognitoDeveloperIdentityProvider(String s, String s1, ClientConfiguration clientConfiguration0, Regions regions0) {
    }

    public AWSAbstractCognitoDeveloperIdentityProvider(String s, String s1, Regions regions0) {
    }

    public AWSAbstractCognitoDeveloperIdentityProvider(String s, String s1, AmazonCognitoIdentity amazonCognitoIdentity0) {
    }

    @Override  // com.amazonaws.auth.AWSAbstractCognitoIdentityProvider
    public abstract String getProviderName();
}

