package com.amazonaws.auth;

public class BasicAWSCredentials implements AWSCredentials {
    private final String accessKey;
    private final String secretKey;

    public BasicAWSCredentials(String s, String s1) {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSAccessKeyId() {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSSecretKey() {
    }
}

