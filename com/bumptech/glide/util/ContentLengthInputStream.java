package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class ContentLengthInputStream extends FilterInputStream {
    private static final String TAG;
    private static final int UNKNOWN;
    private int bBQ;
    private final long contentLength;

    ContentLengthInputStream(InputStream inputStream0, long v) {
    }

    private static int Mmmmmmmmmm(String s) {
    }

    public static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s) {
    }

    public static InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, long v) {
        return new ContentLengthInputStream(inputStream0, v);
    }

    @Override
    public int available() throws IOException {
    }

    private int el(int v) throws IOException {
        if(v >= 0) {
            this.bBQ += v;
            return v;
        }
        if(this.contentLength - ((long)this.bBQ) <= 0L) {
            return v;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.contentLength + ", but read: " + this.bBQ);
    }

    @Override
    public int read() throws IOException {
        int v;
        synchronized(this) {
            v = this.el(super.read());
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

