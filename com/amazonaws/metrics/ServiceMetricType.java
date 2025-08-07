package com.amazonaws.metrics;

public interface ServiceMetricType extends MetricType {
    public static final String DOWNLOAD_BYTE_COUNT_NAME_SUFFIX;
    public static final String DOWNLOAD_THROUGHPUT_NAME_SUFFIX;
    public static final String UPLOAD_BYTE_COUNT_NAME_SUFFIX;
    public static final String UPLOAD_THROUGHPUT_NAME_SUFFIX;

    String getServiceName();
}

