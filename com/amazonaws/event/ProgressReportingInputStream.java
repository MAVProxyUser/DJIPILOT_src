package com.amazonaws.event;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ProgressReportingInputStream extends SdkFilterInputStream {
    private static final int BYTES_IN_KB;
    private static final int THRESHOLD_IN_KB;
    private boolean fireCompletedEvent;
    private final ProgressListenerCallbackExecutor listenerCallbackExecutor;
    private int notificationThreshold;
    private int unnotifiedByteCount;

    public ProgressReportingInputStream(InputStream inputStream0, ProgressListenerCallbackExecutor progressListenerCallbackExecutor0) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void close() throws IOException {
    }

    public boolean getFireCompletedEvent() {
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
        int v2 = super.read(arr_b, v, v1);
        if(v2 == -1) {
            this.notifyCompleted();
        }
        if(v2 != -1) {
            this.notify(v2);
        }
        return v2;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }

    public void setFireCompletedEvent(boolean z) {
    }

    public void setNotificationThreshold(int v) {
        this.notificationThreshold = v * 0x400;
    }
}

