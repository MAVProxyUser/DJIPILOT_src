package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class OldCTSBlockCipher extends BufferedBlockCipher {
    private int blockSize;

    public OldCTSBlockCipher(BlockCipher blockCipher0) {
        if(!(blockCipher0 instanceof OFBBlockCipher) && !(blockCipher0 instanceof CFBBlockCipher)) {
            this.cipher = blockCipher0;
            this.blockSize = blockCipher0.getBlockSize();
            this.buf = new byte[this.blockSize * 2];
            this.bufOff = 0;
            return;
        }
        throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int getOutputSize(int v) {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int getUpdateOutputSize(int v) {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BufferedBlockCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException, IllegalStateException {
    }
}

