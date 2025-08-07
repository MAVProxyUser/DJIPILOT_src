package com.amap.api.mapcore.util;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class ia implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int e;

    public ia(InputStream inputStream0, int v, Charset charset0) {
    }

    public ia(InputStream inputStream0, Charset charset0) {
    }

    static Charset a(ia ia0) {
    }

    public String a() throws IOException {

        class com.amap.api.mapcore.util.ia.1 extends ByteArrayOutputStream {
            final ia a;

            com.amap.api.mapcore.util.ia.1(ia ia0, int v) {
            }

            @Override
            public String toString() {
            }
        }

    }

    private void b() throws IOException {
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

