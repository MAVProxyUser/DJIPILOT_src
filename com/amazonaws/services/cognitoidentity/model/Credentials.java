package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Date;

public class Credentials implements Serializable {
    private String accessKeyId;
    private Date expiration;
    private String secretKey;
    private String sessionToken;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAccessKeyId() {
    }

    public Date getExpiration() {
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getSessionToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setAccessKeyId(String s) {
        this.accessKeyId = s;
    }

    public void setExpiration(Date date0) {
    }

    public void setSecretKey(String s) {
    }

    public void setSessionToken(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getAccessKeyId() != null) {
            stringBuilder0.append("AccessKeyId: " + this.getAccessKeyId() + ",");
        }
        if(this.getSecretKey() != null) {
            stringBuilder0.append("SecretKey: " + this.getSecretKey() + ",");
        }
        if(this.getSessionToken() != null) {
            stringBuilder0.append("SessionToken: " + this.getSessionToken() + ",");
        }
        if(this.getExpiration() != null) {
            stringBuilder0.append("Expiration: " + this.getExpiration());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public Credentials withAccessKeyId(String s) {
    }

    public Credentials withExpiration(Date date0) {
    }

    public Credentials withSecretKey(String s) {
    }

    public Credentials withSessionToken(String s) {
    }
}

