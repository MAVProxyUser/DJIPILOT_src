package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.RC5Parameters;

public class RC532Engine implements BlockCipher {
    private static final int P32;
    private static final int Q32;
    private int[] _S;
    private int _noRounds;
    private boolean forEncryption;

    private int bytesToWord(byte[] arr_b, int v) {
        return (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int v2 = this.bytesToWord(arr_b, v);
        int v3 = this.bytesToWord(arr_b, v + 4);
        for(int v4 = this._noRounds; v4 >= 1; --v4) {
            v3 = this.rotateRight(v3 - this._S[v4 * 2 + 1], v2) ^ v2;
            v2 = this.rotateRight(v2 - this._S[v4 * 2], v3) ^ v3;
        }
        this.wordToBytes(v2 - this._S[0], arr_b1, v1);
        this.wordToBytes(v3 - this._S[1], arr_b1, v1 + 4);
        return 8;
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int v2 = this.bytesToWord(arr_b, v) + this._S[0];
        int v3 = this.bytesToWord(arr_b, v + 4) + this._S[1];
        for(int v4 = 1; v4 <= this._noRounds; ++v4) {
            v2 = this.rotateLeft(v2 ^ v3, v3) + this._S[v4 * 2];
            v3 = this.rotateLeft(v3 ^ v2, v2) + this._S[v4 * 2 + 1];
        }
        this.wordToBytes(v2, arr_b1, v1);
        this.wordToBytes(v3, arr_b1, v1 + 4);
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
        if((cipherParameters0 instanceof RC5Parameters)) {
            this._noRounds = ((RC5Parameters)cipherParameters0).getRounds();
            this.setKey(((RC5Parameters)cipherParameters0).getKey());
            this.forEncryption = z;
            return;
        }
        if((cipherParameters0 instanceof KeyParameter)) {
            this.setKey(((KeyParameter)cipherParameters0).getKey());
            this.forEncryption = z;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to RC532 init - " + cipherParameters0.getClass().getName());
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        return this.forEncryption ? this.encryptBlock(arr_b, v, arr_b1, v1) : this.decryptBlock(arr_b, v, arr_b1, v1);
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private int rotateLeft(int v, int v1) {
    }

    private int rotateRight(int v, int v1) {
    }

    private void setKey(byte[] arr_b) {
    }

    private void wordToBytes(int v, byte[] arr_b, int v1) {
    }
}

