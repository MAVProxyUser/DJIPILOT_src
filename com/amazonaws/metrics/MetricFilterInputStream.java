package com.amazonaws.metrics;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class MetricFilterInputStream extends SdkFilterInputStream {
    private final ByteThroughputHelper helper;

    public MetricFilterInputStream(ThroughputMetricType throughputMetricType0, InputStream inputStream0) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void close() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public final boolean isMetricActivated() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

