package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class SkipjackEngine implements BlockCipher {
    static final int BLOCK_SIZE;
    private boolean encrypting;
    static short[] ftable;
    private int[] key0;
    private int[] key1;
    private int[] key2;
    private int[] key3;

    static {
    }

    public int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    public int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int g(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "SKIPJACK";
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    private int h(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

