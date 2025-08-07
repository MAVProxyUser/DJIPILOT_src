package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.s3.model.ProgressEvent;
import com.amazonaws.services.s3.model.ProgressListener;
import java.io.IOException;
import java.io.InputStream;

public class ProgressReportingInputStream extends SdkFilterInputStream {
    private static final int NOTIFICATION_THRESHOLD;
    private boolean fireCompletedEvent;
    private final ProgressListener listener;
    private int unnotifiedByteCount;

    public ProgressReportingInputStream(InputStream inputStream0, ProgressListener progressListener0) {
        super(inputStream0);
        this.listener = progressListener0;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void close() throws IOException {
    }

    public boolean getFireCompletedEvent() {
        return this.fireCompletedEvent;
    }

    private void notify(int v) {
    }

    private void notifyCompleted() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
        super.reset();
        ProgressEvent progressEvent0 = new ProgressEvent(this.unnotifiedByteCount);
        progressEvent0.setEventCode(0x20);
        this.listener.progressChanged(progressEvent0);
        this.unnotifiedByteCount = 0;
    }

    public void setFireCompletedEvent(boolean z) {
    }
}

