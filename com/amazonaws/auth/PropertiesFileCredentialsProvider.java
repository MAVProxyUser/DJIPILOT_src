package com.amazonaws.auth;

public class PropertiesFileCredentialsProvider implements AWSCredentialsProvider {
    private final String credentialsFilePath;

    public PropertiesFileCredentialsProvider(String s) {
        if(s != null) {
            this.credentialsFilePath = s;
            return;
        }
        throw new IllegalArgumentException("Credentials file path cannot be null");
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.credentialsFilePath + ")";
    }
}

