package com.amazonaws.auth;

public class AnonymousAWSCredentials implements AWSCredentials {
    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSAccessKeyId() {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSSecretKey() {
    }
}

