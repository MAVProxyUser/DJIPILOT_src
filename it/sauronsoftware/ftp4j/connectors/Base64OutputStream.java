package it.sauronsoftware.ftp4j.connectors;

import java.io.IOException;
import java.io.OutputStream;

class Base64OutputStream extends OutputStream {
    private int nuR;
    private int nuS;
    private int nuT;
    private int nuU;
    private OutputStream outputStream;

    public Base64OutputStream(OutputStream outputStream0) {
    }

    public Base64OutputStream(OutputStream outputStream0, int v) {
    }

    @Override
    public void close() throws IOException {
    }

    protected void commit() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
    }
}

