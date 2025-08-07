package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class RC2Engine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private boolean encrypting;
    private static byte[] piTable;
    private int[] workingKey;

    static {
    }

    private void decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private void encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int[] generateWorkingKey(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public final int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private int rotateWordLeft(int v, int v1) {
    }
}

