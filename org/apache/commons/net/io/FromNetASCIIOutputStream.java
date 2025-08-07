package org.apache.commons.net.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class FromNetASCIIOutputStream extends FilterOutputStream {
    private boolean __lastWasCR;

    public FromNetASCIIOutputStream(OutputStream outputStream0) {
        super(outputStream0);
        this.__lastWasCR = false;
    }

    private void __write(int v) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

