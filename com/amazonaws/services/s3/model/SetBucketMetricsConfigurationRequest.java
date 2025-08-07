package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.s3.model.metrics.MetricsConfiguration;
import java.io.Serializable;

public class SetBucketMetricsConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private MetricsConfiguration metricsConfiguration;

    public SetBucketMetricsConfigurationRequest() {
    }

    public SetBucketMetricsConfigurationRequest(String s, MetricsConfiguration metricsConfiguration0) {
        this.bucketName = s;
        this.metricsConfiguration = metricsConfiguration0;
    }

    public String getBucketName() {
    }

    public MetricsConfiguration getMetricsConfiguration() {
        return this.metricsConfiguration;
    }

    public void setBucketName(String s) {
    }

    public void setMetricsConfiguration(MetricsConfiguration metricsConfiguration0) {
        this.metricsConfiguration = metricsConfiguration0;
    }

    public SetBucketMetricsConfigurationRequest withBucketName(String s) {
    }

    public SetBucketMetricsConfigurationRequest withMetricsConfiguration(MetricsConfiguration metricsConfiguration0) {
    }
}

