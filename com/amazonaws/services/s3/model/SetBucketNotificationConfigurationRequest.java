package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketNotificationConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketNotificationConfiguration notificationConfiguration;

    public SetBucketNotificationConfigurationRequest(BucketNotificationConfiguration bucketNotificationConfiguration0, String s) {
    }

    public SetBucketNotificationConfigurationRequest(String s, BucketNotificationConfiguration bucketNotificationConfiguration0) {
    }

    @Deprecated
    public String getBucket() {
        return this.bucketName;
    }

    public String getBucketName() {
    }

    @Deprecated
    public BucketNotificationConfiguration getBucketNotificationConfiguration() {
        return this.notificationConfiguration;
    }

    public BucketNotificationConfiguration getNotificationConfiguration() {
    }

    public void setBucket(String s) {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setBucketNotificationConfiguration(BucketNotificationConfiguration bucketNotificationConfiguration0) {
    }

    public void setNotificationConfiguration(BucketNotificationConfiguration bucketNotificationConfiguration0) {
    }

    public SetBucketNotificationConfigurationRequest withBucketName(String s) {
    }

    public SetBucketNotificationConfigurationRequest withNotificationConfiguration(BucketNotificationConfiguration bucketNotificationConfiguration0) {
    }
}

