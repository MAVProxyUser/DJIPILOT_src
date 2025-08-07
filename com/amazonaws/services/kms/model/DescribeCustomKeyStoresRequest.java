package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DescribeCustomKeyStoresRequest extends AmazonWebServiceRequest implements Serializable {
    private String customKeyStoreId;
    private String customKeyStoreName;
    private Integer limit;
    private String marker;

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomKeyStoreId() {
    }

    public String getCustomKeyStoreName() {
    }

    public Integer getLimit() {
    }

    public String getMarker() {
    }

    @Override
    public int hashCode() {
    }

    public void setCustomKeyStoreId(String s) {
    }

    public void setCustomKeyStoreName(String s) {
    }

    public void setLimit(Integer integer0) {
    }

    public void setMarker(String s) {
    }

    @Override
    public String toString() {
    }

    public DescribeCustomKeyStoresRequest withCustomKeyStoreId(String s) {
    }

    public DescribeCustomKeyStoresRequest withCustomKeyStoreName(String s) {
    }

    public DescribeCustomKeyStoresRequest withLimit(Integer integer0) {
    }

    public DescribeCustomKeyStoresRequest withMarker(String s) {
    }
}

