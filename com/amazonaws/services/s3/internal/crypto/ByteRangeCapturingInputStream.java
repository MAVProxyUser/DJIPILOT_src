package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ByteRangeCapturingInputStream extends SdkFilterInputStream {
    private final byte[] block;
    private int blockPosition;
    private final long endingPosition;
    private int markedBlockPosition;
    private long markedStreamPosition;
    private final long startingPosition;
    private long streamPosition;

    public ByteRangeCapturingInputStream(InputStream inputStream0, long v, long v1) {
    }

    public byte[] getBlock() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void mark(int v) {
        synchronized(this) {
            super.mark(v);
            if(this.markSupported()) {
                this.markedStreamPosition = this.streamPosition;
                this.markedBlockPosition = this.blockPosition;
            }
        }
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

