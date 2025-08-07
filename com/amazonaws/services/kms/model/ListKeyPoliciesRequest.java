package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListKeyPoliciesRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private Integer limit;
    private String marker;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof ListKeyPoliciesRequest)) {
            return false;
        }
        if(((((ListKeyPoliciesRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ListKeyPoliciesRequest)object0).getKeyId() != null && !((ListKeyPoliciesRequest)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        if(((((ListKeyPoliciesRequest)object0).getLimit() == null ? 1 : 0) ^ (this.getLimit() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ListKeyPoliciesRequest)object0).getLimit() != null && !((ListKeyPoliciesRequest)object0).getLimit().equals(this.getLimit())) {
            return false;
        }
        return ((((ListKeyPoliciesRequest)object0).getMarker() == null ? 1 : 0) ^ (this.getMarker() == null ? 1 : 0)) != 0 ? false : ((ListKeyPoliciesRequest)object0).getMarker() == null || (((ListKeyPoliciesRequest)object0).getMarker().equals(this.getMarker()));
    }

    public String getKeyId() {
    }

    public Integer getLimit() {
    }

    public String getMarker() {
        return this.marker;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getLimit() == null ? 0 : this.getLimit().hashCode();
        if(this.getMarker() != null) {
            v = this.getMarker().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setKeyId(String s) {
    }

    public void setLimit(Integer integer0) {
    }

    public void setMarker(String s) {
    }

    @Override
    public String toString() {
    }

    public ListKeyPoliciesRequest withKeyId(String s) {
    }

    public ListKeyPoliciesRequest withLimit(Integer integer0) {
    }

    public ListKeyPoliciesRequest withMarker(String s) {
    }
}

