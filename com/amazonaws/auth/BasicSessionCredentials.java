package com.amazonaws.auth;

public class BasicSessionCredentials implements AWSSessionCredentials {
    private final String awsAccessKey;
    private final String awsSecretKey;
    private final String sessionToken;

    public BasicSessionCredentials(String s, String s1, String s2) {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSAccessKeyId() {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSSecretKey() {
        return this.awsSecretKey;
    }

    @Override  // com.amazonaws.auth.AWSSessionCredentials
    public String getSessionToken() {
    }
}

