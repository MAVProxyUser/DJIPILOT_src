package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GetPublicKeyRequest extends AmazonWebServiceRequest implements Serializable {
    private List grantTokens;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
        return this.keyId;
    }

    @Override
    public int hashCode() {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    @Override
    public String toString() {
    }

    public GetPublicKeyRequest withGrantTokens(Collection collection0) {
    }

    public GetPublicKeyRequest withGrantTokens(String[] arr_s) {
        if(this.getGrantTokens() == null) {
            this.grantTokens = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.grantTokens.add(arr_s[v]);
        }
        return this;
    }

    public GetPublicKeyRequest withKeyId(String s) {
    }
}

