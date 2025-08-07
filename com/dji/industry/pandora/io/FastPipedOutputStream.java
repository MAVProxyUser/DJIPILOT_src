package com.dji.industry.pandora.io;

import java.io.IOException;
import java.io.OutputStream;

public class FastPipedOutputStream extends OutputStream {
    private FastPipedInputStream ccO;

    public FastPipedOutputStream(FastPipedInputStream fastPipedInputStream0) {
    }

    @Override
    public void close() throws IOException {
        this.ccO.done();
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
        this.write(arr_b, 0, arr_b.length);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

