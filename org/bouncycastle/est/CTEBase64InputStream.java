package org.bouncycastle.est;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

class CTEBase64InputStream extends InputStream {
    protected final byte[] data;
    protected final OutputStream dataOutputStream;
    protected boolean end;
    protected final Long max;
    protected final byte[] rawBuf;
    protected long read;
    protected int rp;
    protected final InputStream src;
    protected int wp;

    public CTEBase64InputStream(InputStream inputStream0, Long long0) {

        class org.bouncycastle.est.CTEBase64InputStream.1 extends OutputStream {
            org.bouncycastle.est.CTEBase64InputStream.1(CTEBase64InputStream cTEBase64InputStream0) {
            }

            @Override
            public void write(int v) throws IOException {
            }
        }

    }

    @Override
    public void close() throws IOException {
    }

    protected int pullFromSrc() throws IOException {
    }

    @Override
    public int read() throws IOException {
    }
}

