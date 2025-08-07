package org.bouncycastle.util.io;

import java.io.IOException;
import java.io.OutputStream;

public class TeeOutputStream extends OutputStream {
    private OutputStream output1;
    private OutputStream output2;

    public TeeOutputStream(OutputStream outputStream0, OutputStream outputStream1) {
        this.output1 = outputStream0;
        this.output2 = outputStream1;
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
        this.output1.write(arr_b, v, v1);
        this.output2.write(arr_b, v, v1);
    }
}

