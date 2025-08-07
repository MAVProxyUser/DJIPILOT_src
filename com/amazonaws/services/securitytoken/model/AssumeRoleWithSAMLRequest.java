package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class AssumeRoleWithSAMLRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer durationSeconds;
    private String policy;
    private List policyArns;
    private String principalArn;
    private String roleArn;
    private String sAMLAssertion;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof AssumeRoleWithSAMLRequest)) {
            return false;
        }
        if(((((AssumeRoleWithSAMLRequest)object0).getRoleArn() == null ? 1 : 0) ^ (this.getRoleArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithSAMLRequest)object0).getRoleArn() != null && !((AssumeRoleWithSAMLRequest)object0).getRoleArn().equals(this.getRoleArn())) {
            return false;
        }
        if(((((AssumeRoleWithSAMLRequest)object0).getPrincipalArn() == null ? 1 : 0) ^ (this.getPrincipalArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithSAMLRequest)object0).getPrincipalArn() != null && !((AssumeRoleWithSAMLRequest)object0).getPrincipalArn().equals(this.getPrincipalArn())) {
            return false;
        }
        if(((((AssumeRoleWithSAMLRequest)object0).getSAMLAssertion() == null ? 1 : 0) ^ (this.getSAMLAssertion() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithSAMLRequest)object0).getSAMLAssertion() != null && !((AssumeRoleWithSAMLRequest)object0).getSAMLAssertion().equals(this.getSAMLAssertion())) {
            return false;
        }
        if(((((AssumeRoleWithSAMLRequest)object0).getPolicyArns() == null ? 1 : 0) ^ (this.getPolicyArns() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithSAMLRequest)object0).getPolicyArns() != null && !((AssumeRoleWithSAMLRequest)object0).getPolicyArns().equals(this.getPolicyArns())) {
            return false;
        }
        if(((((AssumeRoleWithSAMLRequest)object0).getPolicy() == null ? 1 : 0) ^ (this.getPolicy() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithSAMLRequest)object0).getPolicy() != null && !((AssumeRoleWithSAMLRequest)object0).getPolicy().equals(this.getPolicy())) {
            return false;
        }
        return ((((AssumeRoleWithSAMLRequest)object0).getDurationSeconds() == null ? 1 : 0) ^ (this.getDurationSeconds() == null ? 1 : 0)) != 0 ? false : ((AssumeRoleWithSAMLRequest)object0).getDurationSeconds() == null || (((AssumeRoleWithSAMLRequest)object0).getDurationSeconds().equals(this.getDurationSeconds()));
    }

    public Integer getDurationSeconds() {
    }

    public String getPolicy() {
    }

    public List getPolicyArns() {
    }

    public String getPrincipalArn() {
    }

    public String getRoleArn() {
    }

    public String getSAMLAssertion() {
    }

    @Override
    public int hashCode() {
    }

    public void setDurationSeconds(Integer integer0) {
    }

    public void setPolicy(String s) {
        this.policy = s;
    }

    public void setPolicyArns(Collection collection0) {
        if(collection0 == null) {
            this.policyArns = null;
            return;
        }
        this.policyArns = new ArrayList(collection0);
    }

    public void setPrincipalArn(String s) {
        this.principalArn = s;
    }

    public void setRoleArn(String s) {
    }

    public void setSAMLAssertion(String s) {
    }

    @Override
    public String toString() {
    }

    public AssumeRoleWithSAMLRequest withDurationSeconds(Integer integer0) {
        this.durationSeconds = integer0;
        return this;
    }

    public AssumeRoleWithSAMLRequest withPolicy(String s) {
    }

    public AssumeRoleWithSAMLRequest withPolicyArns(Collection collection0) {
    }

    public AssumeRoleWithSAMLRequest withPolicyArns(PolicyDescriptorType[] arr_policyDescriptorType) {
    }

    public AssumeRoleWithSAMLRequest withPrincipalArn(String s) {
    }

    public AssumeRoleWithSAMLRequest withRoleArn(String s) {
    }

    public AssumeRoleWithSAMLRequest withSAMLAssertion(String s) {
    }
}

