package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class AbstractRepeatableCipherInputStream extends SdkFilterInputStream {
    private final Object cipherFactory;
    private boolean hasBeenAccessed;
    private final InputStream unencryptedDataStream;

    protected AbstractRepeatableCipherInputStream(InputStream inputStream0, FilterInputStream filterInputStream0, Object object0) {
    }

    protected abstract FilterInputStream createCipherInputStream(InputStream arg1, Object arg2);

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void mark(int v) {
        this.abortIfNeeded();
        if(!this.hasBeenAccessed) {
            this.unencryptedDataStream.mark(v);
            return;
        }
        throw new UnsupportedOperationException("Marking is only supported before your first call to read or skip.");
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public boolean markSupported() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public long skip(long v) throws IOException {
        this.hasBeenAccessed = true;
        return super.skip(v);
    }
}

