package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class MarkEnforcingInputStream extends FilterInputStream {
    private static final int END_OF_STREAM;
    private static final int UNSET;
    private int bBX;

    public MarkEnforcingInputStream(InputStream inputStream0) {
        super(inputStream0);
        this.bBX = 0x80000000;
    }

    private void Kkkkkkkkkkkk(long v) {
    }

    private long Kkkkkkkkkkkkk(long v) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = (int)this.Kkkkkkkkkkkkk(((long)v1));
        if(v2 == -1) {
            return -1;
        }
        int v3 = super.read(arr_b, v, v2);
        this.Kkkkkkkkkkkk(((long)v3));
        return v3;
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
    }
}

