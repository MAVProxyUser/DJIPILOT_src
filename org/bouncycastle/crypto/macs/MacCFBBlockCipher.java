package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;

class MacCFBBlockCipher {
    private byte[] IV;
    private int blockSize;
    private byte[] cfbOutV;
    private byte[] cfbV;
    private BlockCipher cipher;

    public MacCFBBlockCipher(BlockCipher blockCipher0, int v) {
    }

    public String getAlgorithmName() {
    }

    public int getBlockSize() {
    }

    void getMacBlock(byte[] arr_b) {
    }

    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    public void reset() {
    }
}

