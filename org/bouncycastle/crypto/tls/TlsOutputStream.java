package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.OutputStream;

class TlsOutputStream extends OutputStream {
    private byte[] buf;
    private TlsProtocol handler;

    TlsOutputStream(TlsProtocol tlsProtocol0) {
    }

    @Override
    public void close() throws IOException {
        this.handler.close();
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

