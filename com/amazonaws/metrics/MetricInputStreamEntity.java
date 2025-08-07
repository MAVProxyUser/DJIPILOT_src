package com.amazonaws.metrics;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.InputStreamEntity;

public class MetricInputStreamEntity extends InputStreamEntity {
    private static final int BUFFER_SIZE;
    private final ByteThroughputHelper helper;

    public MetricInputStreamEntity(ThroughputMetricType throughputMetricType0, InputStream inputStream0, long v) {
        super(inputStream0, v);
        this.helper = new ByteThroughputHelper(throughputMetricType0);
    }

    public void writeTo(OutputStream outputStream0) throws IOException {
    }

    private void writeToWithMetrics(OutputStream outputStream0) throws IOException {
    }
}

