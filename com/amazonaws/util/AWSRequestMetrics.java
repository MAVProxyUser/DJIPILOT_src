package com.amazonaws.util;

import com.amazonaws.metrics.MetricType;
import com.amazonaws.metrics.RequestMetricType;
import java.util.List;

public class AWSRequestMetrics {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Field extends Enum implements RequestMetricType {
        private static final Field[] $VALUES;
        public static final enum Field AWSErrorCode;
        public static final enum Field AWSRequestID;
        public static final enum Field BytesProcessed;
        public static final enum Field ClientExecuteTime;
        public static final enum Field CredentialsRequestTime;
        public static final enum Field Exception;
        public static final enum Field HttpClientPoolAvailableCount;
        public static final enum Field HttpClientPoolLeasedCount;
        public static final enum Field HttpClientPoolPendingCount;
        public static final enum Field HttpClientReceiveResponseTime;
        public static final enum Field HttpClientRetryCount;
        public static final enum Field HttpClientSendRequestTime;
        public static final enum Field HttpRequestTime;
        public static final enum Field RedirectLocation;
        public static final enum Field RequestCount;
        public static final enum Field RequestMarshallTime;
        public static final enum Field RequestSigningTime;
        public static final enum Field ResponseProcessingTime;
        public static final enum Field RetryCount;
        public static final enum Field RetryPauseTime;
        public static final enum Field ServiceEndpoint;
        public static final enum Field ServiceName;
        public static final enum Field StatusCode;

        static {
        }

        private Field(String s, int v) {
            super(s, v);
        }

        public static Field valueOf(String s) {
        }

        public static Field[] values() {
        }
    }

    protected final TimingInfo timingInfo;

    public AWSRequestMetrics() {
    }

    protected AWSRequestMetrics(TimingInfo timingInfo0) {
    }

    public void addProperty(MetricType metricType0, Object object0) {
    }

    public void addProperty(String s, Object object0) {
    }

    public void endEvent(MetricType metricType0) {
    }

    public void endEvent(String s) {
    }

    public List getProperty(MetricType metricType0) {
    }

    public List getProperty(String s) {
    }

    public final TimingInfo getTimingInfo() {
    }

    public void incrementCounter(MetricType metricType0) {
    }

    public void incrementCounter(String s) {
    }

    public boolean isEnabled() {
    }

    public void log() {
    }

    public void setCounter(MetricType metricType0, long v) {
    }

    public void setCounter(String s, long v) {
    }

    public void startEvent(MetricType metricType0) {
    }

    public void startEvent(String s) {
    }
}

