package com.dji.industry.pandora.io;

import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

public class FastPipedInputStream extends InputStream {
    private static final String TAG;
    private Buffer ccJ;
    private ByteBuffer ccK;
    private int ccL;
    protected Thread ccM;
    protected Thread ccN;
    protected boolean mClosed;
    private boolean mEnded;

    static {
        FastPipedInputStream.TAG = FastPipedInputStream.class.getSimpleName();
    }

    public FastPipedInputStream(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) throws IOException {
    }

    public void done() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(@Nullable byte[] arr_b) throws IOException {
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

