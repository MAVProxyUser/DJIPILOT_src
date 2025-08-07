package com.google.android.exoplayer.util;

public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY;
    private int size;
    private long[] values;

    public LongArray() {
    }

    public LongArray(int v) {
    }

    public void add(long v) {
    }

    public long get(int v) {
        if(v >= 0 && v < this.size) {
            return this.values[v];
        }
        throw new IndexOutOfBoundsException("Invalid size " + v + ", size is " + this.size);
    }

    public int size() {
    }

    public long[] toArray() {
    }
}

