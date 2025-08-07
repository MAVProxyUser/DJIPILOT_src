package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.s3.model.analytics.AnalyticsConfiguration;
import java.io.Serializable;

public class SetBucketAnalyticsConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private AnalyticsConfiguration analyticsConfiguration;
    private String bucketName;

    public SetBucketAnalyticsConfigurationRequest() {
    }

    public SetBucketAnalyticsConfigurationRequest(String s, AnalyticsConfiguration analyticsConfiguration0) {
        this.bucketName = s;
        this.analyticsConfiguration = analyticsConfiguration0;
    }

    public AnalyticsConfiguration getAnalyticsConfiguration() {
    }

    public String getBucketName() {
    }

    public void setAnalyticsConfiguration(AnalyticsConfiguration analyticsConfiguration0) {
    }

    public void setBucketName(String s) {
    }

    public SetBucketAnalyticsConfigurationRequest withAnalyticsConfiguration(AnalyticsConfiguration analyticsConfiguration0) {
    }

    public SetBucketAnalyticsConfigurationRequest withBucketName(String s) {
    }
}

