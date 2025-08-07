package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class DescribeKeyRequest extends AmazonWebServiceRequest implements Serializable {
    private List grantTokens;
    private String keyId;

    public DescribeKeyRequest() {
        this.grantTokens = new ArrayList();
    }

    @Override
    public boolean equals(Object object0) {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public DescribeKeyRequest withGrantTokens(Collection collection0) {
    }

    public DescribeKeyRequest withGrantTokens(String[] arr_s) {
    }

    public DescribeKeyRequest withKeyId(String s) {
    }
}

