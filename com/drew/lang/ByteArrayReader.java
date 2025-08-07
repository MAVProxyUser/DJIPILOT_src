package com.drew.lang;

import java.io.IOException;

public class ByteArrayReader extends RandomAccessReader {
    private final byte[] _buffer;
    private final int hqr;

    public ByteArrayReader(byte[] arr_b) {
    }

    public ByteArrayReader(byte[] arr_b, int v) {
    }

    @Override  // com.drew.lang.RandomAccessReader
    protected void aH(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    protected boolean aI(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public byte[] aJ(int v, int v1) throws IOException {
        this.aH(v, v1);
        byte[] arr_b = new byte[v1];
        System.arraycopy(this._buffer, v + this.hqr, arr_b, 0, v1);
        return arr_b;
    }

    @Override  // com.drew.lang.RandomAccessReader
    public byte getByte(int v) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public long getLength() {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public int zm(int v) {
    }
}

