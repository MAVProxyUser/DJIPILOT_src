package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DescribeIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof DescribeIdentityRequest)) {
            return false;
        }
        return ((((DescribeIdentityRequest)object0).getIdentityId() == null ? 1 : 0) ^ (this.getIdentityId() == null ? 1 : 0)) != 0 ? false : ((DescribeIdentityRequest)object0).getIdentityId() == null || (((DescribeIdentityRequest)object0).getIdentityId().equals(this.getIdentityId()));
    }

    public String getIdentityId() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityId(String s) {
    }

    @Override
    public String toString() {
    }

    public DescribeIdentityRequest withIdentityId(String s) {
    }
}

