package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class PutKeyPolicyRequest extends AmazonWebServiceRequest implements Serializable {
    private Boolean bypassPolicyLockoutSafetyCheck;
    private String keyId;
    private String policy;
    private String policyName;

    @Override
    public boolean equals(Object object0) {
    }

    public Boolean getBypassPolicyLockoutSafetyCheck() {
    }

    public String getKeyId() {
    }

    public String getPolicy() {
    }

    public String getPolicyName() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getPolicyName() == null ? 0 : this.getPolicyName().hashCode();
        int v3 = this.getPolicy() == null ? 0 : this.getPolicy().hashCode();
        if(this.getBypassPolicyLockoutSafetyCheck() != null) {
            v = this.getBypassPolicyLockoutSafetyCheck().hashCode();
        }
        return (((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public Boolean isBypassPolicyLockoutSafetyCheck() {
    }

    public void setBypassPolicyLockoutSafetyCheck(Boolean boolean0) {
    }

    public void setKeyId(String s) {
    }

    public void setPolicy(String s) {
    }

    public void setPolicyName(String s) {
    }

    @Override
    public String toString() {
    }

    public PutKeyPolicyRequest withBypassPolicyLockoutSafetyCheck(Boolean boolean0) {
    }

    public PutKeyPolicyRequest withKeyId(String s) {
    }

    public PutKeyPolicyRequest withPolicy(String s) {
        this.policy = s;
        return this;
    }

    public PutKeyPolicyRequest withPolicyName(String s) {
    }
}

