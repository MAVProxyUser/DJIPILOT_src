package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;

class TlsInputStream extends InputStream {
    private byte[] buf;
    private TlsProtocol handler;

    TlsInputStream(TlsProtocol tlsProtocol0) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
        this.handler.close();
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

