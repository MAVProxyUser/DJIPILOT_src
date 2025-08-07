package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class RC564Engine implements BlockCipher {
    private static final long P64;
    private static final long Q64;
    private long[] _S;
    private int _noRounds;
    private static final int bytesPerWord;
    private boolean forEncryption;
    private static final int wordSize;

    private long bytesToWord(byte[] arr_b, int v) {
        long v1 = 0L;
        for(int v2 = 7; v2 >= 0; --v2) {
            v1 = (v1 << 8) + ((long)(arr_b[v2 + v] & 0xFF));
        }
        return v1;
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "RC5-64";
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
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

    private long rotateLeft(long v, long v1) {
    }

    private long rotateRight(long v, long v1) {
    }

    private void setKey(byte[] arr_b) {
    }

    private void wordToBytes(long v, byte[] arr_b, int v1) {
    }
}

