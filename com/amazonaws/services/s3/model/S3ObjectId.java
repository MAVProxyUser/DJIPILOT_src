package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class S3ObjectId implements Serializable {
    private final String bucket;
    private final String key;
    private final String versionId;

    public S3ObjectId(S3ObjectIdBuilder s3ObjectIdBuilder0) {
    }

    public S3ObjectId(String s, String s1) {
    }

    public S3ObjectId(String s, String s1, String s2) {
        if(s != null && s1 != null) {
            this.bucket = s;
            this.key = s1;
            this.versionId = s2;
            return;
        }
        throw new IllegalArgumentException("bucket and key must be specified");
    }

    public String getBucket() {
    }

    public String getKey() {
        return this.key;
    }

    public String getVersionId() {
    }

    public InstructionFileId instructionFileId() {
    }

    public InstructionFileId instructionFileId(String s) {
    }

    @Override
    public String toString() {
    }
}

