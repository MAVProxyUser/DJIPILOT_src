package com.amazonaws.services.s3.model.analytics;

import java.io.Serializable;

public class AnalyticsExportDestination implements Serializable {
    private AnalyticsS3BucketDestination s3BucketDestination;

    public AnalyticsS3BucketDestination getS3BucketDestination() {
    }

    public void setS3BucketDestination(AnalyticsS3BucketDestination analyticsS3BucketDestination0) {
        this.s3BucketDestination = analyticsS3BucketDestination0;
    }

    public AnalyticsExportDestination withS3BucketDestination(AnalyticsS3BucketDestination analyticsS3BucketDestination0) {
        this.setS3BucketDestination(analyticsS3BucketDestination0);
        return this;
    }
}

