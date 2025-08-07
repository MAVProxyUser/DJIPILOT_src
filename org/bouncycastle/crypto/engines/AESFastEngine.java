package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

public class AESFastEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private static final byte[] S;
    private static final byte[] Si;
    private static final int[] T;
    private static final int[] Tinv;
    private int[][] WorkingKey;
    private boolean forEncryption;
    private static final int m1;
    private static final int m2;
    private static final int m3;
    private static final int m4;
    private static final int m5;
    private static final int[] rcon;

    static {
    }

    public AESFastEngine() {
        this.WorkingKey = (int[][])0;
    }

    private static int FFmulX(int v) {
    }

    private static int FFmulX2(int v) {
    }

    private void decryptBlock(int[][] arr2_v) {
    }

    private void encryptBlock(int[][] arr2_v) {
    }

    private int[][] generateWorkingKey(byte[] arr_b, boolean z) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "AES";
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof KeyParameter)) {
            this.WorkingKey = this.generateWorkingKey(((KeyParameter)cipherParameters0).getKey(), z);
            this.forEncryption = z;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherParameters0.getClass().getName());
    }

    private static int inv_mcol(int v) {
    }

    private void packBlock(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        if(this.WorkingKey != null) {
            if(v + 16 <= arr_b.length) {
                if(v1 + 16 <= arr_b1.length) {
                    this.unpackBlock(arr_b, v);
                    if(this.forEncryption) {
                        this.encryptBlock(this.WorkingKey);
                    }
                    else {
                        this.decryptBlock(this.WorkingKey);
                    }
                    this.packBlock(arr_b1, v1);
                    return 16;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("AES engine not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private static int shift(int v, int v1) {
    }

    private static int subWord(int v) {
    }

    private void unpackBlock(byte[] arr_b, int v) {
    }
}

