package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public class NoekeonEngine implements BlockCipher {
    private boolean _forEncryption;
    private boolean _initialised;
    private int[] decryptKeys;
    private static final int genericSize;
    private static final int[] nullVector;
    private static final int[] roundConstants;
    private int[] state;
    private int[] subKeys;

    static {
    }

    private int bytesToIntBig(byte[] arr_b, int v) {
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private void gamma(int[] arr_v) {
        arr_v[1] ^= ~arr_v[3] & ~arr_v[2];
        arr_v[0] ^= arr_v[2] & arr_v[1];
        int v = arr_v[3];
        arr_v[3] = arr_v[0];
        arr_v[0] = v;
        arr_v[2] ^= arr_v[0] ^ arr_v[1] ^ arr_v[3];
        arr_v[1] ^= ~arr_v[3] & ~arr_v[2];
        arr_v[0] ^= arr_v[1] & arr_v[2];
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Noekeon";
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private void intToBytesBig(int v, byte[] arr_b, int v1) {
    }

    private void pi1(int[] arr_v) {
    }

    private void pi2(int[] arr_v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        if(this._initialised) {
            if(v + 16 <= arr_b.length) {
                if(v1 + 16 <= arr_b1.length) {
                    return this._forEncryption ? this.encryptBlock(arr_b, v, arr_b1, v1) : this.decryptBlock(arr_b, v, arr_b1, v1);
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("Noekeon not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private int rotl(int v, int v1) {
    }

    private void setKey(byte[] arr_b) {
    }

    private void theta(int[] arr_v, int[] arr_v1) {
    }
}

