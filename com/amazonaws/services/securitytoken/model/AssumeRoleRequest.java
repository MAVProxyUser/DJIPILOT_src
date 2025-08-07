package com.amazonaws.services.securitytoken.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class AssumeRoleRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer durationSeconds;
    private String externalId;
    private String policy;
    private List policyArns;
    private String roleArn;
    private String roleSessionName;
    private String serialNumber;
    private List tags;
    private String tokenCode;
    private List transitiveTagKeys;

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getDurationSeconds() {
    }

    public String getExternalId() {
    }

    public String getPolicy() {
    }

    public List getPolicyArns() {
    }

    public String getRoleArn() {
    }

    public String getRoleSessionName() {
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public List getTags() {
    }

    public String getTokenCode() {
    }

    public List getTransitiveTagKeys() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getRoleArn() == null ? 0 : this.getRoleArn().hashCode();
        int v2 = this.getRoleSessionName() == null ? 0 : this.getRoleSessionName().hashCode();
        int v3 = this.getPolicyArns() == null ? 0 : this.getPolicyArns().hashCode();
        int v4 = this.getPolicy() == null ? 0 : this.getPolicy().hashCode();
        int v5 = this.getDurationSeconds() == null ? 0 : this.getDurationSeconds().hashCode();
        int v6 = this.getTags() == null ? 0 : this.getTags().hashCode();
        int v7 = this.getTransitiveTagKeys() == null ? 0 : this.getTransitiveTagKeys().hashCode();
        int v8 = this.getExternalId() == null ? 0 : this.getExternalId().hashCode();
        int v9 = this.getSerialNumber() == null ? 0 : this.getSerialNumber().hashCode();
        if(this.getTokenCode() != null) {
            v = this.getTokenCode().hashCode();
        }
        return (((((((((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v;
    }

    public void setDurationSeconds(Integer integer0) {
        this.durationSeconds = integer0;
    }

    public void setExternalId(String s) {
    }

    public void setPolicy(String s) {
    }

    public void setPolicyArns(Collection collection0) {
    }

    public void setRoleArn(String s) {
        this.roleArn = s;
    }

    public void setRoleSessionName(String s) {
    }

    public void setSerialNumber(String s) {
    }

    public void setTags(Collection collection0) {
    }

    public void setTokenCode(String s) {
        this.tokenCode = s;
    }

    public void setTransitiveTagKeys(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public AssumeRoleRequest withDurationSeconds(Integer integer0) {
    }

    public AssumeRoleRequest withExternalId(String s) {
        this.externalId = s;
        return this;
    }

    public AssumeRoleRequest withPolicy(String s) {
    }

    public AssumeRoleRequest withPolicyArns(Collection collection0) {
    }

    public AssumeRoleRequest withPolicyArns(PolicyDescriptorType[] arr_policyDescriptorType) {
    }

    public AssumeRoleRequest withRoleArn(String s) {
        this.roleArn = s;
        return this;
    }

    public AssumeRoleRequest withRoleSessionName(String s) {
    }

    public AssumeRoleRequest withSerialNumber(String s) {
    }

    public AssumeRoleRequest withTags(Collection collection0) {
    }

    public AssumeRoleRequest withTags(Tag[] arr_tag) {
    }

    public AssumeRoleRequest withTokenCode(String s) {
    }

    public AssumeRoleRequest withTransitiveTagKeys(Collection collection0) {
    }

    public AssumeRoleRequest withTransitiveTagKeys(String[] arr_s) {
    }
}

