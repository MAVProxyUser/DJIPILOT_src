package com.amazonaws.auth;

public class ClasspathPropertiesFileCredentialsProvider implements AWSCredentialsProvider {
    private final String credentialsFilePath;
    private static String defaultPropertiesFile;

    static {
    }

    public ClasspathPropertiesFileCredentialsProvider() {
    }

    public ClasspathPropertiesFileCredentialsProvider(String s) {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    @Override  // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
    }

    @Override
    public String toString() {
    }
}

