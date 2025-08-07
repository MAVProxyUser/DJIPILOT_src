package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetAccessKeyInfoRequest extends AmazonWebServiceRequest implements Serializable {
    private String accessKeyId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GetAccessKeyInfoRequest)) {
            return false;
        }
        return ((((GetAccessKeyInfoRequest)object0).getAccessKeyId() == null ? 1 : 0) ^ (this.getAccessKeyId() == null ? 1 : 0)) != 0 ? false : ((GetAccessKeyInfoRequest)object0).getAccessKeyId() == null || (((GetAccessKeyInfoRequest)object0).getAccessKeyId().equals(this.getAccessKeyId()));
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    @Override
    public int hashCode() {
    }

    public void setAccessKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public GetAccessKeyInfoRequest withAccessKeyId(String s) {
    }
}

