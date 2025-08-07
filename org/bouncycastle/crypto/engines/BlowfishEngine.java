package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public final class BlowfishEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private static final int[] KP;
    private static final int[] KS0;
    private static final int[] KS1;
    private static final int[] KS2;
    private static final int[] KS3;
    private final int[] P;
    private static final int P_SZ;
    private static final int ROUNDS;
    private final int[] S0;
    private final int[] S1;
    private final int[] S2;
    private final int[] S3;
    private static final int SBOX_SK;
    private boolean encrypting;
    private byte[] workingKey;

    static {
    }

    private void Bits32ToBytes(int v, byte[] arr_b, int v1) {
    }

    private int BytesTo32bits(byte[] arr_b, int v) {
    }

    private int F(int v) {
    }

    private void decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private void encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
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
    public final int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private void processTable(int v, int v1, int[] arr_v) {
        int v2 = v1;
        int v3 = v;
        int v4 = 0;
        while(v4 < arr_v.length) {
            int v5 = v3 ^ this.P[0];
            for(int v6 = 1; v6 < 16; v6 += 2) {
                v2 ^= this.F(v5) ^ this.P[v6];
                v5 ^= this.F(v2) ^ this.P[v6 + 1];
            }
            arr_v[v4] = v2 ^ this.P[17];
            arr_v[v4 + 1] = v5;
            int v7 = arr_v[v4];
            v4 += 2;
            v2 = v5;
            v3 = v7;
        }
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private void setKey(byte[] arr_b) {
    }
}

