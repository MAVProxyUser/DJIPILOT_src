package com.drew.lang;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class StreamReader extends SequentialReader {
    static final boolean $assertionsDisabled;
    private final InputStream hqF;
    private long hqK;

    static {
    }

    public StreamReader(InputStream inputStream0) {
        if(inputStream0 != null) {
            this.hqF = inputStream0;
            this.hqK = 0L;
            return;
        }
        throw new NullPointerException();
    }

    @Override  // com.drew.lang.SequentialReader
    public void Wwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = 0;
        while(v2 != v1) {
            int v3 = this.hqF.read(arr_b, v + v2, v1 - v2);
            if(v3 != -1) {
                v2 += v3;
                continue;
            }
            throw new EOFException("End of data reached.");
        }
        this.hqK += (long)v2;
    }

    @Override  // com.drew.lang.SequentialReader
    public boolean Xx(long v) throws IOException {
    }

    private long Zzzzzzzzzzz(long v) throws IOException {
    }

    @Override  // com.drew.lang.SequentialReader
    public int available() {
    }

    @Override  // com.drew.lang.SequentialReader
    public byte getByte() throws IOException {
    }

    @Override  // com.drew.lang.SequentialReader
    public byte[] getBytes(int v) throws IOException {
    }

    @Override  // com.drew.lang.SequentialReader
    public long getPosition() {
    }

    @Override  // com.drew.lang.SequentialReader
    public void skip(long v) throws IOException {
    }
}

