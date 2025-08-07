package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class PaddedBlockCipher extends BufferedBlockCipher {
    public PaddedBlockCipher(BlockCipher blockCipher0) {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int getOutputSize(int v) {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int getUpdateOutputSize(int v) {
        int v1 = v + this.bufOff;
        int v2 = v1 % this.buf.length;
        return v2 == 0 ? v1 - this.buf.length : v1 - v2;
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
        int v1;
        if(this.bufOff == this.buf.length) {
            v1 = this.cipher.processBlock(this.buf, 0, arr_b, v);
            this.bufOff = 0;
        }
        else {
            v1 = 0;
        }
        int v2 = this.bufOff;
        this.bufOff = v2 + 1;
        this.buf[v2] = b;
        return v1;
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException, IllegalStateException {
    }
}

