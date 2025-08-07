package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class BucketVersioningConfiguration implements Serializable {
    public static final String ENABLED;
    public static final String OFF;
    public static final String SUSPENDED;
    private Boolean isMfaDeleteEnabled;
    private String status;

    public BucketVersioningConfiguration() {
        this.isMfaDeleteEnabled = null;
        this.setStatus("Off");
    }

    public BucketVersioningConfiguration(String s) {
    }

    public String getStatus() {
    }

    public Boolean isMfaDeleteEnabled() {
    }

    public void setMfaDeleteEnabled(Boolean boolean0) {
    }

    public void setStatus(String s) {
    }

    public BucketVersioningConfiguration withMfaDeleteEnabled(Boolean boolean0) {
        this.setMfaDeleteEnabled(boolean0);
        return this;
    }

    public BucketVersioningConfiguration withStatus(String s) {
    }
}

