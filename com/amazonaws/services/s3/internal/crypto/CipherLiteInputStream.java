package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class CipherLiteInputStream extends SdkFilterInputStream {
    private static final int BYTE_MASK;
    private static final int DEFAULT_IN_BUFFER_SIZE;
    private static final int MAX_RETRY;
    private final byte[] bufin;
    private byte[] bufout;
    private CipherLite cipherLite;
    private int currPos;
    private boolean eof;
    private final boolean lastMultiPart;
    private int maxPos;
    private final boolean multipart;

    protected CipherLiteInputStream(InputStream inputStream0) {
    }

    public CipherLiteInputStream(InputStream inputStream0, CipherLite cipherLite0) {
        this(inputStream0, cipherLite0, 0x200, false, false);
    }

    public CipherLiteInputStream(InputStream inputStream0, CipherLite cipherLite0, int v) {
    }

    public CipherLiteInputStream(InputStream inputStream0, CipherLite cipherLite0, int v, boolean z, boolean z1) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int available() {
        this.abortIfNeeded();
        return this.maxPos - this.currPos;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void close() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void mark(int v) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public boolean markSupported() {
    }

    private int nextChunk() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    void renewCipherLite() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }

    final void resetInternal() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public long skip(long v) throws IOException {
    }
}

