package com.loc;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public final class at implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int e;

    public at(InputStream inputStream0, Charset charset0) {
        this(inputStream0, charset0, 0);
    }

    private at(InputStream inputStream0, Charset charset0, byte b) {
    }

    static Charset a(at at0) {
    }

    public final String a() throws IOException {

        final class com.loc.at.1 extends ByteArrayOutputStream {
            final at a;

            com.loc.at.1(at at0, int v) {
            }

            @Override
            public final String toString() {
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
    public final void close() throws IOException {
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

