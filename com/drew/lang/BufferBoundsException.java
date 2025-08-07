package com.drew.lang;

import java.io.IOException;

public final class BufferBoundsException extends IOException {
    private static final long serialVersionUID;

    public BufferBoundsException(int v, int v1, long v2) {
    }

    public BufferBoundsException(String s) {
        super(s);
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, long v2) {
        if(v < 0) {
            return String.format("Attempt to read from buffer using a negative index (%d)", v);
        }
        if(v1 < 0) {
            return String.format("Number of requested bytes cannot be negative (%d)", v1);
        }
        return ((long)v) + ((long)v1) - 1L <= 0x7FFFFFFFL ? String.format("Attempt to read from beyond end of underlying data source (requested index: %d, requested count: %d, max index: %d)", v, v1, ((long)(v2 - 1L))) : String.format("Number of requested bytes summed with starting index exceed maximum range of signed 32 bit integers (requested index: %d, requested count: %d)", v, v1);
    }
}

