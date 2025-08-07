package com.amazonaws.services.s3.model.analytics;

import java.io.Serializable;

public class AnalyticsS3BucketDestination implements Serializable {
    private String bucketAccountId;
    private String bucketArn;
    private String format;
    private String prefix;

    public String getBucketAccountId() {
    }

    public String getBucketArn() {
    }

    public String getFormat() {
    }

    public String getPrefix() {
    }

    public void setBucketAccountId(String s) {
    }

    public void setBucketArn(String s) {
    }

    public void setFormat(AnalyticsS3ExportFileFormat analyticsS3ExportFileFormat0) {
    }

    public void setFormat(String s) {
    }

    public void setPrefix(String s) {
    }

    public AnalyticsS3BucketDestination withBucketAccountId(String s) {
    }

    public AnalyticsS3BucketDestination withBucketArn(String s) {
        this.setBucketArn(s);
        return this;
    }

    public AnalyticsS3BucketDestination withFormat(AnalyticsS3ExportFileFormat analyticsS3ExportFileFormat0) {
    }

    public AnalyticsS3BucketDestination withFormat(String s) {
    }

    public AnalyticsS3BucketDestination withPrefix(String s) {
    }
}

