package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;
import java.util.Date;

public class Credentials implements Serializable {
    private String accessKeyId;
    private Date expiration;
    private String secretAccessKey;
    private String sessionToken;

    public Credentials() {
    }

    public Credentials(String s, String s1, String s2, Date date0) {
        this.setAccessKeyId(s);
        this.setSecretAccessKey(s1);
        this.setSessionToken(s2);
        this.setExpiration(date0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getAccessKeyId() {
    }

    public Date getExpiration() {
    }

    public String getSecretAccessKey() {
    }

    public String getSessionToken() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getAccessKeyId() == null ? 0 : this.getAccessKeyId().hashCode();
        int v2 = this.getSecretAccessKey() == null ? 0 : this.getSecretAccessKey().hashCode();
        int v3 = this.getSessionToken() == null ? 0 : this.getSessionToken().hashCode();
        if(this.getExpiration() != null) {
            v = this.getExpiration().hashCode();
        }
        return (((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public void setAccessKeyId(String s) {
    }

    public void setExpiration(Date date0) {
    }

    public void setSecretAccessKey(String s) {
        this.secretAccessKey = s;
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
        if(this.getSecretAccessKey() != null) {
            stringBuilder0.append("SecretAccessKey: " + this.getSecretAccessKey() + ",");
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

    public Credentials withSecretAccessKey(String s) {
    }

    public Credentials withSessionToken(String s) {
    }
}

