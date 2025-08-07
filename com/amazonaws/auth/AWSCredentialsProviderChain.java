package com.amazonaws.auth;

import com.amazonaws.logging.Log;
import java.util.List;

public class AWSCredentialsProviderChain implements AWSCredentialsProvider {
    private List credentialsProviders;
    private AWSCredentialsProvider lastUsedProvider;
    private static final Log log;
    private boolean reuseLastProvider;

    static {
    }

    public AWSCredentialsProviderChain(AWSCredentialsProvider[] arr_aWSCredentialsProvider) {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    public boolean getReuseLastProvider() {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    public void setReuseLastProvider(boolean z) {
    }
}

