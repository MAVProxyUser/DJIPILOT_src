package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class CountingInputStream extends SdkFilterInputStream {
    private long byteCount;

    public CountingInputStream(InputStream inputStream0) {
        super(inputStream0);
        this.byteCount = 0L;
    }

    public long getByteCount() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
        int v = super.read();
        this.byteCount += (v < 0 ? 0L : 1L);
        return v;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = super.read(arr_b, v, v1);
        this.byteCount += (v2 < 0 ? 0L : ((long)v2));
        return v2;
    }
}

