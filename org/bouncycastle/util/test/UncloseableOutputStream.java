package org.bouncycastle.util.test;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class UncloseableOutputStream extends FilterOutputStream {
    public UncloseableOutputStream(OutputStream outputStream0) {
    }

    @Override
    public void close() {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

