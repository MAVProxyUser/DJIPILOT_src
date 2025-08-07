package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class ListBucketAnalyticsConfigurationsResult implements Serializable {
    private List analyticsConfigurationList;
    private String continuationToken;
    private boolean isTruncated;
    private String nextContinuationToken;

    public List getAnalyticsConfigurationList() {
    }

    public String getContinuationToken() {
        return this.continuationToken;
    }

    public String getNextContinuationToken() {
        return this.nextContinuationToken;
    }

    public boolean isTruncated() {
    }

    public void setAnalyticsConfigurationList(List list0) {
    }

    public void setContinuationToken(String s) {
    }

    public void setNextContinuationToken(String s) {
    }

    public void setTruncated(boolean z) {
    }

    public ListBucketAnalyticsConfigurationsResult withAnalyticsConfigurationList(List list0) {
    }

    public ListBucketAnalyticsConfigurationsResult withContinuationToken(String s) {
    }

    public ListBucketAnalyticsConfigurationsResult withNextContinuationToken(String s) {
    }

    public ListBucketAnalyticsConfigurationsResult withTruncated(boolean z) {
    }
}

