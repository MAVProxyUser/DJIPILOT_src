package org.bouncycastle.crypto.tls;

import java.io.InputStream;

public class ByteQueueInputStream extends InputStream {
    private ByteQueue buffer;

    public void addBytes(byte[] arr_b) {
    }

    @Override
    public int available() {
    }

    @Override
    public void close() {
    }

    public int peek(byte[] arr_b) {
        int v = Math.min(this.buffer.available(), arr_b.length);
        this.buffer.read(arr_b, 0, v, 0);
        return v;
    }

    @Override
    public int read() {
    }

    @Override
    public int read(byte[] arr_b) {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
    }

    @Override
    public long skip(long v) {
    }
}

