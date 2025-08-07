package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;

public class IDEAEngine implements BlockCipher {
    private static final int BASE;
    protected static final int BLOCK_SIZE;
    private static final int MASK;
    private int[] workingKey;

    int addInv(int v) {
    }

    private int bytesToWord(byte[] arr_b, int v) {
    }

    private int[] expandKey(byte[] arr_b) {
    }

    private int[] generateWorkingKey(boolean z, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    private void ideaFunc(int[] arr_v, byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof KeyParameter)) {
            this.workingKey = this.generateWorkingKey(z, ((KeyParameter)cipherParameters0).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + cipherParameters0.getClass().getName());
    }

    private int[] invertKey(int[] arr_v) {
    }

    private int mul(int v, int v1) {
    }

    private int mulInv(int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private void wordToBytes(int v, byte[] arr_b, int v1) {
        arr_b[v1] = (byte)(v >>> 8);
        arr_b[v1 + 1] = (byte)v;
    }
}

