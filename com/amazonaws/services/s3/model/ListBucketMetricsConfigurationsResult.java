package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class ListBucketMetricsConfigurationsResult implements Serializable {
    private String continuationToken;
    private boolean isTruncated;
    private List metricsConfigurationList;
    private String nextContinuationToken;

    public String getContinuationToken() {
        return this.continuationToken;
    }

    public List getMetricsConfigurationList() {
        return this.metricsConfigurationList;
    }

    public String getNextContinuationToken() {
        return this.nextContinuationToken;
    }

    public boolean isTruncated() {
    }

    public void setContinuationToken(String s) {
    }

    public void setMetricsConfigurationList(List list0) {
    }

    public void setNextContinuationToken(String s) {
    }

    public void setTruncated(boolean z) {
    }

    public ListBucketMetricsConfigurationsResult withContinuationToken(String s) {
        this.setContinuationToken(s);
        return this;
    }

    public ListBucketMetricsConfigurationsResult withMetricsConfigurationList(List list0) {
    }

    public ListBucketMetricsConfigurationsResult withNextContinuationToken(String s) {
        this.setNextContinuationToken(s);
        return this;
    }

    public ListBucketMetricsConfigurationsResult withTruncated(boolean z) {
    }
}

