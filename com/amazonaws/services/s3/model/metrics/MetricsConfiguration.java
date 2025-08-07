package com.amazonaws.services.s3.model.metrics;

import java.io.Serializable;

public class MetricsConfiguration implements Serializable {
    private MetricsFilter filter;
    private String id;

    public MetricsFilter getFilter() {
        return this.filter;
    }

    public String getId() {
        return this.id;
    }

    public void setFilter(MetricsFilter metricsFilter0) {
    }

    public void setId(String s) {
    }

    public MetricsConfiguration withFilter(MetricsFilter metricsFilter0) {
    }

    public MetricsConfiguration withId(String s) {
        this.setId(s);
        return this;
    }
}

