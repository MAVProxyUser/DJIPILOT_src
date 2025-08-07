package org.bouncycastle.util.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class TeeInputStream extends InputStream {
    private final InputStream input;
    private final OutputStream output;

    public TeeInputStream(InputStream inputStream0, OutputStream outputStream0) {
        this.input = inputStream0;
        this.output = outputStream0;
    }

    @Override
    public void close() throws IOException {
    }

    public OutputStream getOutputStream() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

