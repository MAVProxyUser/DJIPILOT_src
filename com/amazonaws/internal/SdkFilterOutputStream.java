package com.amazonaws.internal;

import java.io.FilterOutputStream;
import java.io.OutputStream;

public class SdkFilterOutputStream extends FilterOutputStream implements MetricAware {
    public SdkFilterOutputStream(OutputStream outputStream0) {
    }

    @Override  // com.amazonaws.internal.MetricAware
    public boolean isMetricActivated() {
    }
}

