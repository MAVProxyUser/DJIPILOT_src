package com.dji.industry.pilot.domain.model;

public class AWSCredentials {
    private long dkE;
    private String mAccessKeyId;
    private String mSecretAccessKey;
    private String mSessionToken;

    public String getAccessKeyId() {
        return this.mAccessKeyId;
    }

    public long getExpiration() {
    }

    public String getSecretAccessKey() {
        return this.mSecretAccessKey;
    }

    public String getSessionToken() {
    }

    public void setAccessKeyId(String s) {
    }

    public void setExpiration(long v) {
    }

    public void setSecretAccessKey(String s) {
    }

    public void setSessionToken(String s) {
    }

    @Override
    public String toString() {
        return "AWSCredentials{mAccessKeyId=\'" + this.mAccessKeyId + '\'' + ", mExpiration=" + this.dkE + ", mSecretAccessKey=\'" + this.mSecretAccessKey + '\'' + ", mSessionToken=\'" + this.mSessionToken + '\'' + '}';
    }
}

