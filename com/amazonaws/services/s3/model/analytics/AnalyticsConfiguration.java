package com.amazonaws.services.s3.model.analytics;

import java.io.Serializable;

public class AnalyticsConfiguration implements Serializable {
    private AnalyticsFilter filter;
    private String id;
    private StorageClassAnalysis storageClassAnalysis;

    public AnalyticsFilter getFilter() {
    }

    public String getId() {
        return this.id;
    }

    public StorageClassAnalysis getStorageClassAnalysis() {
    }

    public void setFilter(AnalyticsFilter analyticsFilter0) {
    }

    public void setId(String s) {
    }

    public void setStorageClassAnalysis(StorageClassAnalysis storageClassAnalysis0) {
        this.storageClassAnalysis = storageClassAnalysis0;
    }

    public AnalyticsConfiguration withFilter(AnalyticsFilter analyticsFilter0) {
    }

    public AnalyticsConfiguration withId(String s) {
        this.setId(s);
        return this;
    }

    public AnalyticsConfiguration withStorageClassAnalysis(StorageClassAnalysis storageClassAnalysis0) {
    }
}

