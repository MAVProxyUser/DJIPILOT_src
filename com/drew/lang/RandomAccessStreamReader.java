package com.drew.lang;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class RandomAccessStreamReader extends RandomAccessReader {
    static final boolean $assertionsDisabled;
    public static final int hqE;
    private final InputStream hqF;
    private final int hqG;
    private final ArrayList hqH;
    private boolean hqI;
    private long hqJ;

    static {
    }

    public RandomAccessStreamReader(InputStream inputStream0) {
    }

    public RandomAccessStreamReader(InputStream inputStream0, int v) {
    }

    public RandomAccessStreamReader(InputStream inputStream0, int v, long v1) {
    }

    @Override  // com.drew.lang.RandomAccessReader
    protected void aH(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    protected boolean aI(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public byte[] aJ(int v, int v1) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public byte getByte(int v) throws IOException {
    }

    @Override  // com.drew.lang.RandomAccessReader
    public long getLength() throws IOException {
        long v = this.hqJ;
        if(v != -1L) {
            return v;
        }
        this.aI(0x7FFFFFFF, 1);
        return this.hqJ;
    }

    @Override  // com.drew.lang.RandomAccessReader
    public int zm(int v) {
        return v;
    }
}

