package com.amazonaws.internal;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;

public class StaticCredentialsProvider implements AWSCredentialsProvider {
    private final AWSCredentials credentials;

    public StaticCredentialsProvider(AWSCredentials aWSCredentials0) {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }
}

