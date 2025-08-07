package com.amazonaws.services.s3.metrics;

import com.amazonaws.metrics.ServiceMetricType;
import com.amazonaws.metrics.SimpleMetricType;
import com.amazonaws.metrics.ThroughputMetricType;

public class S3ServiceMetric extends SimpleMetricType implements ServiceMetricType {
    public static abstract class S3ThroughputMetric extends S3ServiceMetric implements ThroughputMetricType {
        private S3ThroughputMetric(String s) {
        }

        S3ThroughputMetric(String s, com.amazonaws.services.s3.metrics.S3ServiceMetric.1 s3ServiceMetric$10) {
        }
    }

    public static final S3ThroughputMetric S3_DOWLOAD_THROUGHPUT;
    public static final S3ServiceMetric S3_DOWNLOAD_BYTE_COUNT;
    public static final S3ServiceMetric S3_UPLOAD_BYTE_COUNT;
    public static final S3ThroughputMetric S3_UPLOAD_THROUGHPUT;
    static final String SERVICE_NAME_PREFIX;
    private static final S3ServiceMetric[] VALUES;
    private final String name;

    static {
    }

    private S3ServiceMetric(String s) {
    }

    S3ServiceMetric(String s, com.amazonaws.services.s3.metrics.S3ServiceMetric.1 s3ServiceMetric$10) {
    }

    @Override  // com.amazonaws.metrics.ServiceMetricType
    public String getServiceName() {
    }

    private static final String metricName(String s) {
    }

    @Override  // com.amazonaws.metrics.SimpleMetricType, com.amazonaws.metrics.MetricType
    public String name() {
    }

    public static S3ServiceMetric valueOf(String s) {
    }

    public static S3ServiceMetric[] values() {
    }

    final class com.amazonaws.services.s3.metrics.S3ServiceMetric.1 extends S3ThroughputMetric {
        com.amazonaws.services.s3.metrics.S3ServiceMetric.1(String s) {
        }

        @Override  // com.amazonaws.metrics.ThroughputMetricType
        public ServiceMetricType getByteCountMetricType() {
            return com.amazonaws.services.s3.metrics.S3ServiceMetric.1.S3_DOWNLOAD_BYTE_COUNT;
        }
    }


    final class com.amazonaws.services.s3.metrics.S3ServiceMetric.2 extends S3ThroughputMetric {
        com.amazonaws.services.s3.metrics.S3ServiceMetric.2(String s) {
        }

        @Override  // com.amazonaws.metrics.ThroughputMetricType
        public ServiceMetricType getByteCountMetricType() {
            return com.amazonaws.services.s3.metrics.S3ServiceMetric.2.S3_UPLOAD_BYTE_COUNT;
        }
    }

}

