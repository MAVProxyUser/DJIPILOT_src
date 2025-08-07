package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class InputSubstream extends SdkFilterInputStream {
    private final boolean closeSourceStream;
    private long currentPosition;
    private long markedPosition;
    private final long requestedLength;
    private final long requestedOffset;

    public InputSubstream(InputStream inputStream0, long v, long v1, boolean z) {
        super(inputStream0);
        this.markedPosition = 0L;
        this.currentPosition = 0L;
        this.requestedLength = v1;
        this.requestedOffset = v;
        this.closeSourceStream = z;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int available() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void close() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void mark(int v) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }
}

