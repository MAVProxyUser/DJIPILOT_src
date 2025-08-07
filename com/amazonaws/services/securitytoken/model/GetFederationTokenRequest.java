package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class GetFederationTokenRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer durationSeconds;
    private String name;
    private String policy;
    private List policyArns;
    private List tags;

    public GetFederationTokenRequest() {
    }

    public GetFederationTokenRequest(String s) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getDurationSeconds() {
    }

    public String getName() {
    }

    public String getPolicy() {
        return this.policy;
    }

    public List getPolicyArns() {
    }

    public List getTags() {
        return this.tags;
    }

    @Override
    public int hashCode() {
    }

    public void setDurationSeconds(Integer integer0) {
    }

    public void setName(String s) {
    }

    public void setPolicy(String s) {
    }

    public void setPolicyArns(Collection collection0) {
    }

    public void setTags(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public GetFederationTokenRequest withDurationSeconds(Integer integer0) {
    }

    public GetFederationTokenRequest withName(String s) {
    }

    public GetFederationTokenRequest withPolicy(String s) {
        this.policy = s;
        return this;
    }

    public GetFederationTokenRequest withPolicyArns(Collection collection0) {
    }

    public GetFederationTokenRequest withPolicyArns(PolicyDescriptorType[] arr_policyDescriptorType) {
    }

    public GetFederationTokenRequest withTags(Collection collection0) {
    }

    public GetFederationTokenRequest withTags(Tag[] arr_tag) {
    }
}

