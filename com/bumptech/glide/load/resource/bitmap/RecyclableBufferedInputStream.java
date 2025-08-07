package com.bumptech.glide.load.resource.bitmap;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class RecyclableBufferedInputStream extends FilterInputStream {
    public static class InvalidMarkException extends RuntimeException {
        private static final long serialVersionUID;

        public InvalidMarkException(String s) {
        }
    }

    private static final String TAG;
    private volatile byte[] buf;
    private int count;
    private int marklimit;
    private int markpos;
    private int pos;

    public RecyclableBufferedInputStream(InputStream inputStream0, byte[] arr_b) {
    }

    private static IOException CK() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public void CL() {
        __monitor_enter(this);
        this.marklimit = this.buf.length;
        __monitor_exit(this);
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, byte[] arr_b) throws IOException {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
        int v1;
        byte[] arr_b;
        synchronized(this) {
            arr_b = this.buf;
            InputStream inputStream0 = this.in;
            if(arr_b == null || inputStream0 == null) {
                throw RecyclableBufferedInputStream.CK();
            }
            if(this.pos >= this.count && this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, arr_b) == -1) {
                return -1;
            }
            goto label_7;
        }
        return -1;
        try {
        label_7:
            if(arr_b != this.buf) {
                arr_b = this.buf;
                if(arr_b != null) {
                    goto label_11;
                }
                throw RecyclableBufferedInputStream.CK();
            }
        label_11:
            if(this.count - this.pos <= 0) {
                return -1;
            }
            int v = this.pos;
            this.pos = v + 1;
            v1 = arr_b[v];
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v1 & 0xFF;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
    }
}

