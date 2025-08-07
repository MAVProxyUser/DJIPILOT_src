package org.bouncycastle.util.io;

import java.io.IOException;
import java.io.OutputStream;

public class BufferingOutputStream extends OutputStream {
    private final byte[] buf;
    private int bufOff;
    private final OutputStream other;

    public BufferingOutputStream(OutputStream outputStream0) {
    }

    public BufferingOutputStream(OutputStream outputStream0, int v) {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
        int v1 = this.bufOff;
        this.bufOff = v1 + 1;
        this.buf[v1] = (byte)v;
        if(this.bufOff == this.buf.length) {
            this.flush();
        }
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

