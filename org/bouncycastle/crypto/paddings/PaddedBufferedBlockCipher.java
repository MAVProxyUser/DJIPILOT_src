package org.bouncycastle.crypto.paddings;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class PaddedBufferedBlockCipher extends BufferedBlockCipher {
    BlockCipherPadding padding;

    public PaddedBufferedBlockCipher(BlockCipher blockCipher0) {
    }

    public PaddedBufferedBlockCipher(BlockCipher blockCipher0, BlockCipherPadding blockCipherPadding0) {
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
        return v2 == 0 ? Math.max(0, v1 - this.buf.length) : v1 - v2;
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException, IllegalStateException {
    }
}

