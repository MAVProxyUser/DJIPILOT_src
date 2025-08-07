package com.amazonaws.services.s3.internal.crypto;

import java.io.IOException;
import java.io.InputStream;

public final class RenewableCipherLiteInputStream extends CipherLiteInputStream {
    private boolean hasBeenAccessed;

    protected RenewableCipherLiteInputStream(InputStream inputStream0) {
    }

    public RenewableCipherLiteInputStream(InputStream inputStream0, CipherLite cipherLite0) {
    }

    public RenewableCipherLiteInputStream(InputStream inputStream0, CipherLite cipherLite0, int v) {
    }

    public RenewableCipherLiteInputStream(InputStream inputStream0, CipherLite cipherLite0, int v, boolean z, boolean z1) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public void mark(int v) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public boolean markSupported() {
        this.abortIfNeeded();
        return this.in.markSupported();
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public int read() throws IOException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public int read(byte[] arr_b) throws IOException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public void reset() throws IOException {
        this.abortIfNeeded();
        this.in.reset();
        this.renewCipherLite();
        this.resetInternal();
        this.hasBeenAccessed = false;
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream
    public long skip(long v) throws IOException {
        this.hasBeenAccessed = true;
        return super.skip(v);
    }
}

