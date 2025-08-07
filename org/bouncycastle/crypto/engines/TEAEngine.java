package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class TEAEngine implements BlockCipher {
    private int _a;
    private int _b;
    private int _c;
    private int _d;
    private boolean _forEncryption;
    private boolean _initialised;
    private static final int block_size;
    private static final int d_sum;
    private static final int delta;
    private static final int rounds;

    public TEAEngine() {
        this._initialised = false;
    }

    private int bytesToInt(byte[] arr_b, int v) {
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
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

    private void setKey(byte[] arr_b) {
    }

    private void unpackInt(int v, byte[] arr_b, int v1) {
    }
}

