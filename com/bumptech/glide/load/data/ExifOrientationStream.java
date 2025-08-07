package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ExifOrientationStream extends FilterInputStream {
    private static final int bur;
    private static final byte[] bus;
    private static final int but;
    private static final int buu;
    private final byte buv;
    private int position;

    static {
    }

    public ExifOrientationStream(InputStream inputStream0, int v) {
        super(inputStream0);
        if(v >= -1 && v <= 8) {
            this.buv = (byte)v;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + v);
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
        long v1 = super.skip(v);
        if(v1 > 0L) {
            this.position = (int)(((long)this.position) + v1);
        }
        return v1;
    }
}

