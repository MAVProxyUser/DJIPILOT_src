package com.amazonaws.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class SdkFilterInputStream extends FilterInputStream implements MetricAware {
    protected SdkFilterInputStream(InputStream inputStream0) {
    }

    protected void abort() {
    }

    protected final void abortIfNeeded() {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override  // com.amazonaws.internal.MetricAware
    public boolean isMetricActivated() {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
        this.abortIfNeeded();
        return this.in.read();
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
    }
}

