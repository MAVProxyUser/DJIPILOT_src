package org.bouncycastle.jcajce.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.io.InvalidCipherTextIOException;

public class CipherInputStream extends FilterInputStream {
    private byte[] buf;
    private int bufOff;
    private final Cipher cipher;
    private boolean finalized;
    private final byte[] inputBuffer;
    private int maxBuf;

    public CipherInputStream(InputStream inputStream0, Cipher cipher0) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    private byte[] finaliseCipher() throws InvalidCipherTextIOException {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    private int nextChunk() throws IOException {
        int v;
        if(this.finalized) {
            return -1;
        }
        this.bufOff = 0;
        this.maxBuf = 0;
        while(true) {
        label_4:
            v = this.maxBuf;
            if(v != 0) {
                return v;
            }
            int v1 = this.in.read(this.inputBuffer);
            if(v1 == -1) {
                this.buf = this.finaliseCipher();
                byte[] arr_b = this.buf;
                if(arr_b != null && arr_b.length != 0) {
                    this.maxBuf = arr_b.length;
                    return this.maxBuf;
                }
                return -1;
            }
            this.buf = this.cipher.update(this.inputBuffer, 0, v1);
            byte[] arr_b1 = this.buf;
            if(arr_b1 == null) {
                goto label_4;
            }
            this.maxBuf = arr_b1.length;
        }
        return v;
    }

    @Override
    public int read() throws IOException {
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

