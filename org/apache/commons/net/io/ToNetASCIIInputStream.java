package org.apache.commons.net.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class ToNetASCIIInputStream extends FilterInputStream {
    private static final int __LAST_WAS_CR;
    private static final int __LAST_WAS_NL;
    private static final int __NOTHING_SPECIAL;
    private int __status;

    public ToNetASCIIInputStream(InputStream inputStream0) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

