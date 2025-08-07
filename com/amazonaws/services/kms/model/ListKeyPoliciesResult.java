package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListKeyPoliciesResult implements Serializable {
    private String nextMarker;
    private List policyNames;
    private Boolean truncated;

    @Override
    public boolean equals(Object object0) {
    }

    public String getNextMarker() {
    }

    public List getPolicyNames() {
    }

    public Boolean getTruncated() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isTruncated() {
        return this.truncated;
    }

    public void setNextMarker(String s) {
    }

    public void setPolicyNames(Collection collection0) {
    }

    public void setTruncated(Boolean boolean0) {
        this.truncated = boolean0;
    }

    @Override
    public String toString() {
    }

    public ListKeyPoliciesResult withNextMarker(String s) {
    }

    public ListKeyPoliciesResult withPolicyNames(Collection collection0) {
    }

    public ListKeyPoliciesResult withPolicyNames(String[] arr_s) {
        if(this.getPolicyNames() == null) {
            this.policyNames = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.policyNames.add(arr_s[v]);
        }
        return this;
    }

    public ListKeyPoliciesResult withTruncated(Boolean boolean0) {
    }
}

