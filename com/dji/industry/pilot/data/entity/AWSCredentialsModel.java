package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.AWSCredentials;

public class AWSCredentialsModel {
    private String mAccessKeyId;
    private Long mExpiration;
    private String mSecretAccessKey;
    private String mSessionToken;

    public AWSCredentials fromModel() {
        AWSCredentials aWSCredentials0 = new AWSCredentials();
        aWSCredentials0.setAccessKeyId(this.mAccessKeyId);
        aWSCredentials0.setExpiration(((long)this.mExpiration) * 1000L);
        aWSCredentials0.setSecretAccessKey(this.mSecretAccessKey);
        aWSCredentials0.setSessionToken(this.mSessionToken);
        return aWSCredentials0;
    }

    public String getAccessKeyId() {
    }

    public Long getExpiration() {
    }

    public String getSecretAccessKey() {
    }

    public String getSessionToken() {
    }

    public void setAccessKeyId(String s) {
    }

    public void setExpiration(Long long0) {
        this.mExpiration = long0;
    }

    public void setSecretAccessKey(String s) {
    }

    public void setSessionToken(String s) {
    }
}

