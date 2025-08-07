package org.bouncycastle.crypto.io;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.modes.AEADBlockCipher;

public class CipherOutputStream extends FilterOutputStream {
    private AEADBlockCipher aeadBlockCipher;
    private byte[] buf;
    private BufferedBlockCipher bufferedBlockCipher;
    private final byte[] oneByte;
    private StreamCipher streamCipher;

    public CipherOutputStream(OutputStream outputStream0, BufferedBlockCipher bufferedBlockCipher0) {
    }

    public CipherOutputStream(OutputStream outputStream0, StreamCipher streamCipher0) {
    }

    public CipherOutputStream(OutputStream outputStream0, AEADBlockCipher aEADBlockCipher0) {
        super(outputStream0);
        this.oneByte = new byte[1];
        this.aeadBlockCipher = aEADBlockCipher0;
    }

    @Override
    public void close() throws IOException {
        CipherIOException cipherIOException0;
        this.ensureCapacity(0, true);
        try {
            if(this.bufferedBlockCipher != null) {
                int v = this.bufferedBlockCipher.doFinal(this.buf, 0);
                if(v != 0) {
                    this.out.write(this.buf, 0, v);
                }
            }
            else if(this.aeadBlockCipher != null) {
                int v1 = this.aeadBlockCipher.doFinal(this.buf, 0);
                if(v1 != 0) {
                    this.out.write(this.buf, 0, v1);
                }
            }
            else if(this.streamCipher != null) {
                this.streamCipher.reset();
            }
        }
        catch(InvalidCipherTextException invalidCipherTextException0) {
            cipherIOException0 = new InvalidCipherTextIOException("Error finalising cipher data", invalidCipherTextException0);
            goto label_22;
        }
        catch(Exception exception0) {
            cipherIOException0 = new CipherIOException("Error closing stream: ", exception0);
            goto label_22;
        }
        cipherIOException0 = null;
        try {
        label_22:
            this.flush();
            this.out.close();
        }
        catch(IOException iOException0) {
            if(cipherIOException0 != null) {
                iOException0 = cipherIOException0;
            }
            goto label_32;
        }
        iOException0 = cipherIOException0;
    label_32:
        if(iOException0 == null) {
            return;
        }
        throw iOException0;
    }

    private void ensureCapacity(int v, boolean z) {
    }

    @Override
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
        this.ensureCapacity(v1, false);
        BufferedBlockCipher bufferedBlockCipher0 = this.bufferedBlockCipher;
        if(bufferedBlockCipher0 == null) {
            AEADBlockCipher aEADBlockCipher0 = this.aeadBlockCipher;
            if(aEADBlockCipher0 == null) {
                this.streamCipher.processBytes(arr_b, v, v1, this.buf, 0);
                this.out.write(this.buf, 0, v1);
            }
            else {
                int v3 = aEADBlockCipher0.processBytes(arr_b, v, v1, this.buf, 0);
                if(v3 != 0) {
                    this.out.write(this.buf, 0, v3);
                    return;
                }
            }
        }
        else {
            int v2 = bufferedBlockCipher0.processBytes(arr_b, v, v1, this.buf, 0);
            if(v2 != 0) {
                this.out.write(this.buf, 0, v2);
                return;
            }
        }
    }
}

