package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public class RC6Engine implements BlockCipher {
    private static final int LGW;
    private static final int P32;
    private static final int Q32;
    private int[] _S;
    private static final int _noRounds;
    private static final int bytesPerWord;
    private boolean forEncryption;
    private static final int wordSize;

    public RC6Engine() {
        this._S = null;
    }

    private int bytesToWord(byte[] arr_b, int v) {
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
        if(this._S != null) {
            if(v + 16 <= arr_b.length) {
                if(16 + v1 <= arr_b1.length) {
                    return this.forEncryption ? this.encryptBlock(arr_b, v, arr_b1, v1) : this.decryptBlock(arr_b, v, arr_b1, v1);
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("RC6 engine not initialised");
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

