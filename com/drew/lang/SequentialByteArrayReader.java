package com.drew.lang;

import java.io.EOFException;
import java.io.IOException;

public class SequentialByteArrayReader extends SequentialReader {
    private int _index;
    private final byte[] hpl;

    public SequentialByteArrayReader(byte[] arr_b) {
    }

    public SequentialByteArrayReader(byte[] arr_b, int v) {
    }

    @Override  // com.drew.lang.SequentialReader
    public void Wwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = this._index;
        byte[] arr_b1 = this.hpl;
        if(v2 + v1 <= arr_b1.length) {
            System.arraycopy(arr_b1, v2, arr_b, v, v1);
            this._index += v1;
            return;
        }
        throw new EOFException("End of data reached.");
    }

    @Override  // com.drew.lang.SequentialReader
    public boolean Xx(long v) throws IOException {
        if(v >= 0L) {
            this._index = (int)(((long)this._index) + v);
            byte[] arr_b = this.hpl;
            if(this._index > arr_b.length) {
                this._index = arr_b.length;
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException("n must be zero or greater.");
    }

    @Override  // com.drew.lang.SequentialReader
    public int available() {
    }

    @Override  // com.drew.lang.SequentialReader
    public byte getByte() throws IOException {
    }

    @Override  // com.drew.lang.SequentialReader
    public byte[] getBytes(int v) throws IOException {
        int v1 = this._index;
        byte[] arr_b = this.hpl;
        if(v1 + v <= arr_b.length) {
            byte[] arr_b1 = new byte[v];
            System.arraycopy(arr_b, v1, arr_b1, 0, v);
            this._index += v;
            return arr_b1;
        }
        throw new EOFException("End of data reached.");
    }

    @Override  // com.drew.lang.SequentialReader
    public long getPosition() {
    }

    @Override  // com.drew.lang.SequentialReader
    public void skip(long v) throws IOException {
    }
}

