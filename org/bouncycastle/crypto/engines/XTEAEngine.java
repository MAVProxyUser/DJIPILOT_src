package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;

public class XTEAEngine implements BlockCipher {
    private int[] _S;
    private boolean _forEncryption;
    private boolean _initialised;
    private int[] _sum0;
    private int[] _sum1;
    private static final int block_size;
    private static final int delta;
    private static final int rounds;

    public XTEAEngine() {
        this._S = new int[4];
        this._sum0 = new int[0x20];
        this._sum1 = new int[0x20];
        this._initialised = false;
    }

    private int bytesToInt(byte[] arr_b, int v) {
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int v2 = this.bytesToInt(arr_b, v);
        int v3 = this.bytesToInt(arr_b, v + 4);
        for(int v4 = 0; v4 < 0x20; ++v4) {
            v2 += (v3 << 4 ^ v3 >>> 5) + v3 ^ this._sum0[v4];
            v3 += (v2 << 4 ^ v2 >>> 5) + v2 ^ this._sum1[v4];
        }
        this.unpackInt(v2, arr_b1, v1);
        this.unpackInt(v3, arr_b1, v1 + 4);
        return 8;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof KeyParameter)) {
            this._forEncryption = z;
            this._initialised = true;
            this.setKey(((KeyParameter)cipherParameters0).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to TEA init - " + cipherParameters0.getClass().getName());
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

