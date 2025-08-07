package org.bouncycastle.crypto.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.SkippingCipher;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.modes.AEADBlockCipher;

public class CipherInputStream extends FilterInputStream {
    private static final int INPUT_BUF_SIZE;
    private AEADBlockCipher aeadBlockCipher;
    private byte[] buf;
    private int bufOff;
    private BufferedBlockCipher bufferedBlockCipher;
    private boolean finalized;
    private byte[] inBuf;
    private byte[] markBuf;
    private int markBufOff;
    private long markPosition;
    private int maxBuf;
    private SkippingCipher skippingCipher;
    private StreamCipher streamCipher;

    public CipherInputStream(InputStream inputStream0, BufferedBlockCipher bufferedBlockCipher0) {
        this(inputStream0, bufferedBlockCipher0, 0x800);
    }

    public CipherInputStream(InputStream inputStream0, BufferedBlockCipher bufferedBlockCipher0, int v) {
    }

    public CipherInputStream(InputStream inputStream0, StreamCipher streamCipher0) {
        this(inputStream0, streamCipher0, 0x800);
    }

    public CipherInputStream(InputStream inputStream0, StreamCipher streamCipher0, int v) {
    }

    public CipherInputStream(InputStream inputStream0, AEADBlockCipher aEADBlockCipher0) {
    }

    public CipherInputStream(InputStream inputStream0, AEADBlockCipher aEADBlockCipher0, int v) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    private void ensureCapacity(int v, boolean z) {
        if(z) {
            BufferedBlockCipher bufferedBlockCipher0 = this.bufferedBlockCipher;
            if(bufferedBlockCipher0 == null) {
                AEADBlockCipher aEADBlockCipher0 = this.aeadBlockCipher;
                if(aEADBlockCipher0 != null) {
                    v = aEADBlockCipher0.getOutputSize(v);
                }
            }
            else {
                v = bufferedBlockCipher0.getOutputSize(v);
            }
        }
        else {
            BufferedBlockCipher bufferedBlockCipher1 = this.bufferedBlockCipher;
            if(bufferedBlockCipher1 == null) {
                AEADBlockCipher aEADBlockCipher1 = this.aeadBlockCipher;
                if(aEADBlockCipher1 != null) {
                    v = aEADBlockCipher1.getUpdateOutputSize(v);
                }
            }
            else {
                v = bufferedBlockCipher1.getUpdateOutputSize(v);
            }
        }
        if(this.buf == null || this.buf.length < v) {
            this.buf = new byte[v];
        }
    }

    private void finaliseCipher() throws IOException {
        int v;
        try {
            this.finalized = true;
            this.ensureCapacity(0, true);
            if(this.bufferedBlockCipher != null) {
                v = this.bufferedBlockCipher.doFinal(this.buf, 0);
                this.maxBuf = v;
                return;
            }
            if(this.aeadBlockCipher != null) {
                v = this.aeadBlockCipher.doFinal(this.buf, 0);
                this.maxBuf = v;
                return;
            }
            this.maxBuf = 0;
            return;
        }
        catch(InvalidCipherTextException invalidCipherTextException0) {
            throw new InvalidCipherTextIOException("Error finalising cipher", invalidCipherTextException0);
        }
        catch(Exception exception0) {
            throw new IOException("Error finalising cipher " + exception0);
        }
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    private int nextChunk() throws IOException {
    }

    @Override
    public int read() throws IOException {
        if(this.bufOff >= this.maxBuf && this.nextChunk() < 0) {
            return -1;
        }
        int v = this.bufOff;
        this.bufOff = v + 1;
        return this.buf[v] & 0xFF;
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void reset() throws IOException {
        if(this.skippingCipher != null) {
            this.in.reset();
            this.skippingCipher.seekTo(this.markPosition);
            byte[] arr_b = this.markBuf;
            if(arr_b != null) {
                this.buf = arr_b;
            }
            this.bufOff = this.markBufOff;
            return;
        }
        throw new IOException("cipher must implement SkippingCipher to be used with reset()");
    }

    @Override
    public long skip(long v) throws IOException {
    }
}

