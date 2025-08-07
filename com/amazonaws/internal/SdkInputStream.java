package com.amazonaws.internal;

import java.io.IOException;
import java.io.InputStream;

public abstract class SdkInputStream extends InputStream implements MetricAware {
    protected void abort() throws IOException {
    }

    protected final void abortIfNeeded() {
    }

    protected abstract InputStream getWrappedInputStream();

    @Override  // com.amazonaws.internal.MetricAware
    public final boolean isMetricActivated() {
    }
}

