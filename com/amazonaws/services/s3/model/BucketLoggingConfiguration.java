package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class BucketLoggingConfiguration implements Serializable {
    private String destinationBucketName;
    private String logFilePrefix;

    public BucketLoggingConfiguration() {
    }

    public BucketLoggingConfiguration(String s, String s1) {
    }

    public String getDestinationBucketName() {
    }

    public String getLogFilePrefix() {
    }

    public boolean isLoggingEnabled() {
        return this.destinationBucketName != null && this.logFilePrefix != null;
    }

    public void setDestinationBucketName(String s) {
    }

    public void setLogFilePrefix(String s) {
    }

    @Override
    public String toString() {
    }
}

