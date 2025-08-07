package it.sauronsoftware.ftp4j.connectors;

import java.io.IOException;
import java.io.InputStream;

class Base64InputStream extends InputStream {
    private int[] buffer;
    private boolean eof;
    private InputStream inputStream;
    private int nuQ;

    public Base64InputStream(InputStream inputStream0) {
        this.nuQ = 0;
        this.eof = false;
        this.inputStream = inputStream0;
    }

    private void acquire() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public int read() throws IOException {
    }
}

