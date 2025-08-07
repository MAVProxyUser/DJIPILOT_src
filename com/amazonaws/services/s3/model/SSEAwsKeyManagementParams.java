package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class SSEAwsKeyManagementParams implements Serializable {
    private final String awsKmsKeyId;

    public SSEAwsKeyManagementParams() {
        this.awsKmsKeyId = null;
    }

    public SSEAwsKeyManagementParams(String s) {
    }

    public String getAwsKmsKeyId() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String getEncryption() {
    }
}

