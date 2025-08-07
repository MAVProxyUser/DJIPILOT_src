package com.drew.lang;

import java.io.IOException;
import java.io.RandomAccessFile;

public class RandomAccessFileReader extends RandomAccessReader {
    static final boolean $assertionsDisabled;
    private final RandomAccessFile hqA;
    private final long hqB;
    private int hqC;
    private final int hqr;

    static {
    }

    public RandomAccessFileReader(RandomAccessFile randomAccessFile0) throws IOException {
    }

    public RandomAccessFileReader(RandomAccessFile randomAccessFile0, int v) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    protected void aH(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    protected boolean aI(int v, int v1) throws IOException {
        return v1 >= 0 && v >= 0 && ((long)v) + ((long)v1) - 1L < this.hqB;
    }

    @Override  // com.drew.lang.RandomAccessReader
    public byte[] aJ(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public byte getByte(int v) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public long getLength() {
        return this.hqB;
    }

    @Override  // com.drew.lang.RandomAccessReader
    public int zm(int v) {
    }

    private void zn(int v) throws IOException {
    }
}

