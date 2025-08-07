package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class LengthCheckInputStream extends SdkFilterInputStream {
    public static final boolean EXCLUDE_SKIPPED_BYTES;
    public static final boolean INCLUDE_SKIPPED_BYTES;
    private long dataLength;
    private final long expectedLength;
    private final boolean includeSkipped;
    private long marked;

    public LengthCheckInputStream(InputStream inputStream0, long v, boolean z) {
    }

    private void checkLength(boolean z) {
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

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public long skip(long v) throws IOException {
    }
}

