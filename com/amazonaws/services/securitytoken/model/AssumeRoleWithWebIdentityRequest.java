package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class AssumeRoleWithWebIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer durationSeconds;
    private String policy;
    private List policyArns;
    private String providerId;
    private String roleArn;
    private String roleSessionName;
    private String webIdentityToken;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof AssumeRoleWithWebIdentityRequest)) {
            return false;
        }
        if(((((AssumeRoleWithWebIdentityRequest)object0).getRoleArn() == null ? 1 : 0) ^ (this.getRoleArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithWebIdentityRequest)object0).getRoleArn() != null && !((AssumeRoleWithWebIdentityRequest)object0).getRoleArn().equals(this.getRoleArn())) {
            return false;
        }
        if(((((AssumeRoleWithWebIdentityRequest)object0).getRoleSessionName() == null ? 1 : 0) ^ (this.getRoleSessionName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithWebIdentityRequest)object0).getRoleSessionName() != null && !((AssumeRoleWithWebIdentityRequest)object0).getRoleSessionName().equals(this.getRoleSessionName())) {
            return false;
        }
        if(((((AssumeRoleWithWebIdentityRequest)object0).getWebIdentityToken() == null ? 1 : 0) ^ (this.getWebIdentityToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithWebIdentityRequest)object0).getWebIdentityToken() != null && !((AssumeRoleWithWebIdentityRequest)object0).getWebIdentityToken().equals(this.getWebIdentityToken())) {
            return false;
        }
        if(((((AssumeRoleWithWebIdentityRequest)object0).getProviderId() == null ? 1 : 0) ^ (this.getProviderId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithWebIdentityRequest)object0).getProviderId() != null && !((AssumeRoleWithWebIdentityRequest)object0).getProviderId().equals(this.getProviderId())) {
            return false;
        }
        if(((((AssumeRoleWithWebIdentityRequest)object0).getPolicyArns() == null ? 1 : 0) ^ (this.getPolicyArns() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithWebIdentityRequest)object0).getPolicyArns() != null && !((AssumeRoleWithWebIdentityRequest)object0).getPolicyArns().equals(this.getPolicyArns())) {
            return false;
        }
        if(((((AssumeRoleWithWebIdentityRequest)object0).getPolicy() == null ? 1 : 0) ^ (this.getPolicy() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleWithWebIdentityRequest)object0).getPolicy() != null && !((AssumeRoleWithWebIdentityRequest)object0).getPolicy().equals(this.getPolicy())) {
            return false;
        }
        return ((((AssumeRoleWithWebIdentityRequest)object0).getDurationSeconds() == null ? 1 : 0) ^ (this.getDurationSeconds() == null ? 1 : 0)) != 0 ? false : ((AssumeRoleWithWebIdentityRequest)object0).getDurationSeconds() == null || (((AssumeRoleWithWebIdentityRequest)object0).getDurationSeconds().equals(this.getDurationSeconds()));
    }

    public Integer getDurationSeconds() {
    }

    public String getPolicy() {
    }

    public List getPolicyArns() {
    }

    public String getProviderId() {
    }

    public String getRoleArn() {
    }

    public String getRoleSessionName() {
    }

    public String getWebIdentityToken() {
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
    }

    public void setProviderId(String s) {
        this.providerId = s;
    }

    public void setRoleArn(String s) {
    }

    public void setRoleSessionName(String s) {
    }

    public void setWebIdentityToken(String s) {
    }

    @Override
    public String toString() {
    }

    public AssumeRoleWithWebIdentityRequest withDurationSeconds(Integer integer0) {
    }

    public AssumeRoleWithWebIdentityRequest withPolicy(String s) {
    }

    public AssumeRoleWithWebIdentityRequest withPolicyArns(Collection collection0) {
    }

    public AssumeRoleWithWebIdentityRequest withPolicyArns(PolicyDescriptorType[] arr_policyDescriptorType) {
        if(this.getPolicyArns() == null) {
            this.policyArns = new ArrayList(arr_policyDescriptorType.length);
        }
        for(int v = 0; v < arr_policyDescriptorType.length; ++v) {
            this.policyArns.add(arr_policyDescriptorType[v]);
        }
        return this;
    }

    public AssumeRoleWithWebIdentityRequest withProviderId(String s) {
        this.providerId = s;
        return this;
    }

    public AssumeRoleWithWebIdentityRequest withRoleArn(String s) {
    }

    public AssumeRoleWithWebIdentityRequest withRoleSessionName(String s) {
    }

    public AssumeRoleWithWebIdentityRequest withWebIdentityToken(String s) {
        this.webIdentityToken = s;
        return this;
    }
}

