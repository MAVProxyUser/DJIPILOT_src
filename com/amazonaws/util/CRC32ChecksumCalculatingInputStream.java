package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CRC32;

public class CRC32ChecksumCalculatingInputStream extends SdkFilterInputStream {
    private CRC32 crc32;

    public CRC32ChecksumCalculatingInputStream(InputStream inputStream0) {
    }

    public long getCRC32Checksum() {
        return this.crc32.getValue();
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
        this.abortIfNeeded();
        int v = this.in.read();
        if(v != -1) {
            this.crc32.update(v);
        }
        return v;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
        synchronized(this) {
            this.abortIfNeeded();
            this.crc32.reset();
            this.in.reset();
        }
    }
}

