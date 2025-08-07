package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetSessionTokenRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer durationSeconds;
    private String serialNumber;
    private String tokenCode;

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public String getTokenCode() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getDurationSeconds() == null ? 0 : this.getDurationSeconds().hashCode();
        int v2 = this.getSerialNumber() == null ? 0 : this.getSerialNumber().hashCode();
        if(this.getTokenCode() != null) {
            v = this.getTokenCode().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setDurationSeconds(Integer integer0) {
    }

    public void setSerialNumber(String s) {
    }

    public void setTokenCode(String s) {
    }

    @Override
    public String toString() {
    }

    public GetSessionTokenRequest withDurationSeconds(Integer integer0) {
    }

    public GetSessionTokenRequest withSerialNumber(String s) {
    }

    public GetSessionTokenRequest withTokenCode(String s) {
        this.tokenCode = s;
        return this;
    }
}

