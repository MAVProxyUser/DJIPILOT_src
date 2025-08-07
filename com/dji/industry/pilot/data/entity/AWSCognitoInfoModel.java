package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.AWSCognitoInfo;

public class AWSCognitoInfoModel {
    private AWSRoleUserModel mAssumedRoleUser;
    private String mBucket;
    private AWSCredentialsModel mCredentials;
    private Integer mPackedPolicySize;
    private String mRegion;
    private String mStsEndPoint;

    public AWSCognitoInfo fromModel() {
    }

    public AWSRoleUserModel getAssumedRoleUser() {
    }

    public String getBucket() {
        return this.mBucket;
    }

    public AWSCredentialsModel getCredentials() {
        return this.mCredentials;
    }

    public Integer getPackedPolicySize() {
    }

    public String getRegion() {
    }

    public String getStsEndPoint() {
        return this.mStsEndPoint;
    }

    public void setAssumedRoleUser(AWSRoleUserModel aWSRoleUserModel0) {
    }

    public void setBucket(String s) {
        this.mBucket = s;
    }

    public void setCredentials(AWSCredentialsModel aWSCredentialsModel0) {
    }

    public void setPackedPolicySize(Integer integer0) {
    }

    public void setRegion(String s) {
    }

    public void setStsEndPoint(String s) {
    }

    @Override
    public String toString() {
    }
}

