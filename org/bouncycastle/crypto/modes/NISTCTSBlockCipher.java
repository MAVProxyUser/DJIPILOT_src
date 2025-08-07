package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class NISTCTSBlockCipher extends BufferedBlockCipher {
    public static final int CS1;
    public static final int CS2;
    public static final int CS3;
    private final int blockSize;
    private final int type;

    public NISTCTSBlockCipher(int v, BlockCipher blockCipher0) {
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

