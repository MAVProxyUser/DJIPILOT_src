package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class ListBucketInventoryConfigurationsResult implements Serializable {
    private String continuationToken;
    private List inventoryConfigurationList;
    private boolean isTruncated;
    private String nextContinuationToken;

    public String getContinuationToken() {
    }

    public List getInventoryConfigurationList() {
    }

    public String getNextContinuationToken() {
    }

    public boolean isTruncated() {
        return this.isTruncated;
    }

    public void setContinuationToken(String s) {
    }

    public void setInventoryConfigurationList(List list0) {
        this.inventoryConfigurationList = list0;
    }

    public void setNextContinuationToken(String s) {
    }

    public void setTruncated(boolean z) {
        this.isTruncated = z;
    }

    public ListBucketInventoryConfigurationsResult withContinuationToken(String s) {
    }

    public ListBucketInventoryConfigurationsResult withInventoryConfigurationList(List list0) {
    }

    public ListBucketInventoryConfigurationsResult withNextContinuationToken(String s) {
    }

    public ListBucketInventoryConfigurationsResult withTruncated(boolean z) {
    }
}

