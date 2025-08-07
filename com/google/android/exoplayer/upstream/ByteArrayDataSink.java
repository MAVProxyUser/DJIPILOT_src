package com.google.android.exoplayer.upstream;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public final class ByteArrayDataSink implements DataSink {
    private ByteArrayOutputStream stream;

    @Override  // com.google.android.exoplayer.upstream.DataSink
    public void close() throws IOException {
    }

    public byte[] getData() {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSink
    public DataSink open(DataSpec dataSpec0) throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSink
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

