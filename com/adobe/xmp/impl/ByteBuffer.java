package com.adobe.xmp.impl;

import java.io.IOException;
import java.io.InputStream;

public class ByteBuffer {
    private byte[] buffer;
    private String encoding;
    private int length;

    public ByteBuffer(int v) {
    }

    public ByteBuffer(InputStream inputStream0) throws IOException {
    }

    public ByteBuffer(byte[] arr_b) {
    }

    public ByteBuffer(byte[] arr_b, int v) {
    }

    public ByteBuffer(byte[] arr_b, int v, int v1) {
        this.encoding = null;
        if(v1 <= arr_b.length - v) {
            this.buffer = new byte[v1];
            System.arraycopy(arr_b, v, this.buffer, 0, v1);
            this.length = v1;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Valid length exceeds the buffer length.");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
        this.append(arr_b, 0, arr_b.length);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0) {
    }

    public void append(byte[] arr_b, int v, int v1) {
    }

    public byte byteAt(int v) {
        if(v < this.length) {
            return this.buffer[v];
        }
        throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
    }

    public int charAt(int v) {
    }

    private void ensureCapacity(int v) {
    }

    public InputStream getByteStream() {
    }

    public String getEncoding() {
    }

    public int length() {
    }
}

