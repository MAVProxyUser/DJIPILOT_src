package com.facebook.stetho.server;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class LeakyBufferedInputStream extends BufferedInputStream {
    private boolean mLeaked;
    private boolean mMarked;

    public LeakyBufferedInputStream(InputStream inputStream0, int v) {
    }

    private byte[] clearBufferLocked() {
        byte[] arr_b = new byte[this.count - this.pos];
        System.arraycopy(this.buf, this.pos, arr_b, 0, arr_b.length);
        this.pos = 0;
        this.count = 0;
        return arr_b;
    }

    public InputStream leakBufferAndStream() {
    }

    @Override
    public void mark(int v) {
        synchronized(this) {
            this.throwIfLeaked();
            this.mMarked = true;
            super.mark(v);
        }
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public void reset() throws IOException {
    }

    private void throwIfLeaked() {
    }

    private void throwIfMarked() {
    }
}

