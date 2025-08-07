package com.amazonaws.auth;

public class DefaultAWSCredentialsProviderChain extends AWSCredentialsProviderChain {
    public DefaultAWSCredentialsProviderChain() {
        super(new AWSCredentialsProvider[]{new SystemPropertiesCredentialsProvider(), new ClasspathPropertiesFileCredentialsProvider()});
    }
}

