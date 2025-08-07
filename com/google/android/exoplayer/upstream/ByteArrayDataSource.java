package com.google.android.exoplayer.upstream;

import com.google.android.exoplayer.util.Assertions;
import java.io.IOException;

public final class ByteArrayDataSource implements DataSource {
    private final byte[] data;
    private int readPosition;
    private int remainingBytes;

    public ByteArrayDataSource(byte[] arr_b) {
        Assertions.checkNotNull(arr_b);
        Assertions.checkArgument(arr_b.length > 0);
        this.data = arr_b;
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

