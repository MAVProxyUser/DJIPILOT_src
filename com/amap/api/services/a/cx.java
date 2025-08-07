package com.amap.api.services.a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class cx implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int e;

    public cx(InputStream inputStream0, int v, Charset charset0) {
        if(inputStream0 != null && charset0 != null) {
            if(v >= 0) {
                if(charset0.equals(cy.a)) {
                    this.a = inputStream0;
                    this.b = charset0;
                    this.c = new byte[v];
                    return;
                }
                throw new IllegalArgumentException("Unsupported encoding");
            }
            throw new IllegalArgumentException("capacity <= 0");
        }
        throw new NullPointerException();
    }

    public cx(InputStream inputStream0, Charset charset0) {
    }

    static Charset a(cx cx0) {
    }

    public String a() throws IOException {

        class com.amap.api.services.a.cx.1 extends ByteArrayOutputStream {
            final cx a;

            com.amap.api.services.a.cx.1(cx cx0, int v) {
            }

            @Override
            public String toString() {
            }
        }

    }

    private void b() throws IOException {
        int v = this.a.read(this.c, 0, this.c.length);
        if(v != -1) {
            this.d = 0;
            this.e = v;
            return;
        }
        throw new EOFException();
    }

    @Override
    public void close() throws IOException {
        InputStream inputStream0 = this.a;
        synchronized(inputStream0) {
            if(this.c != null) {
                this.c = null;
                this.a.close();
            }
            return;
        }
    }
}

