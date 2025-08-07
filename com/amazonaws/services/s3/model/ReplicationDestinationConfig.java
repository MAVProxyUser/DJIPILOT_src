package com.amazonaws.services.s3.model;

public class ReplicationDestinationConfig {
    private String bucketARN;
    private String storageClass;

    public String getBucketARN() {
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public void setBucketARN(String s) {
    }

    public void setStorageClass(StorageClass storageClass0) {
    }

    public void setStorageClass(String s) {
    }

    public ReplicationDestinationConfig withBucketARN(String s) {
        this.setBucketARN(s);
        return this;
    }

    public ReplicationDestinationConfig withStorageClass(StorageClass storageClass0) {
    }

    public ReplicationDestinationConfig withStorageClass(String s) {
    }
}

