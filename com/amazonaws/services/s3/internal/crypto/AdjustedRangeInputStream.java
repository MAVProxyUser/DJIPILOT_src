package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.internal.SdkInputStream;
import java.io.IOException;
import java.io.InputStream;

public class AdjustedRangeInputStream extends SdkInputStream {
    private boolean closed;
    private InputStream decryptedContents;
    private long virtualAvailable;

    public AdjustedRangeInputStream(InputStream inputStream0, long v, long v1) throws IOException {
        this.decryptedContents = inputStream0;
        this.closed = false;
        this.initializeForRead(v, v1);
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkInputStream
    public InputStream getWrappedInputStream() {
    }

    private void initializeForRead(long v, long v1) throws IOException {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

