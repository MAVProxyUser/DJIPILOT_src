package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class AESEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private static final byte[] S;
    private static final byte[] Si;
    private static final int[] T0;
    private static final int[] Tinv0;
    private int[][] WorkingKey;
    private boolean forEncryption;
    private static final int m1;
    private static final int m2;
    private static final int m3;
    private static final int m4;
    private static final int m5;
    private static final int[] rcon;
    private byte[] s;

    static {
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
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private static int inv_mcol(int v) {
    }

    private void packBlock(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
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

