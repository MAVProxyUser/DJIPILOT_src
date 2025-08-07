package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private static final byte[] S;
    private static final byte[] Si;
    private int[][] WorkingKey;
    private boolean forEncryption;
    private static final int m1;
    private static final int m2;
    private static final int m3;
    private static final int m4;
    private static final int m5;
    private static final int[] rcon;

    static {
        AESLightEngine.S = new byte[]{99, 0x7C, 0x77, 0x7B, -14, 107, 0x6F, -59, 0x30, 1, 103, 43, -2, -41, -85, 0x76, -54, (byte)0x82, -55, 0x7D, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 0x72, (byte)0xC0, -73, -3, -109, 38, 54, 0x3F, -9, -52, 52, -91, -27, -15, 0x71, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, (byte)0x80, -30, -21, 39, -78, 0x75, 9, (byte)0x83, 44, 26, 27, 110, 90, (byte)0xA0, 82, 59, -42, -77, 41, -29, 0x2F, (byte)0x84, 83, (byte)0xD1, 0, -19, 0x20, -4, (byte)0xB1, 91, 106, -53, -66, 57, 74, 76, 88, -49, (byte)0xD0, -17, -86, -5, 67, 77, 51, (byte)0x85, 69, -7, 2, 0x7F, 80, 60, -97, -88, 81, -93, 0x40, (byte)0x8F, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 0x5F, -105, 68, 23, -60, -89, 0x7E, 61, 100, 93, 25, 0x73, 0x60, (byte)0x81, 0x4F, -36, 34, 42, (byte)0x90, -120, 70, -18, -72, 20, -34, 94, 11, -37, (byte)0xE0, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, (byte)0x91, -107, -28, 0x79, -25, -56, 55, 109, (byte)0x8D, -43, 78, -87, 108, 86, -12, -22, 101, 0x7A, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 0x74, 0x1F, 75, -67, (byte)0x8B, (byte)0x8A, 0x70, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, (byte)0x86, (byte)0xC1, 29, -98, (byte)0xE1, -8, -104, 17, 105, -39, (byte)0x8E, -108, -101, 30, (byte)0x87, -23, -50, 85, 40, -33, (byte)0x8C, (byte)0xA1, (byte)0x89, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
        AESLightEngine.Si = new byte[]{82, 9, 106, -43, 0x30, 54, -91, 56, -65, 0x40, -93, -98, (byte)0x81, -13, -41, -5, 0x7C, -29, 57, (byte)0x82, -101, 0x2F, -1, (byte)0x87, 52, (byte)0x8E, 67, 68, -60, -34, -23, -53, 84, 0x7B, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, (byte)0xA1, 102, 40, -39, 36, -78, 0x76, 91, -94, 73, 109, (byte)0x8B, (byte)0xD1, 37, 0x72, -8, -10, 100, (byte)0x86, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 0x70, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, (byte)0x8D, -99, (byte)0x84, (byte)0x90, -40, -85, 0, (byte)0x8C, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, (byte)0xD0, 44, 30, (byte)0x8F, -54, 0x3F, 15, 2, (byte)0xC1, -81, -67, 3, 1, 19, (byte)0x8A, 107, 58, (byte)0x91, 17, 65, 0x4F, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 0x73, -106, -84, 0x74, 34, -25, -83, 53, (byte)0x85, -30, -7, 55, -24, 28, 0x75, -33, 110, 71, -15, 26, 0x71, 29, 41, -59, (byte)0x89, 0x6F, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 0x79, 0x20, -102, -37, (byte)0xC0, -2, 120, -51, 90, -12, 0x1F, -35, -88, 51, -120, 7, -57, 49, (byte)0xB1, 18, 16, 89, 39, (byte)0x80, -20, 0x5F, 0x60, 81, 0x7F, -87, 25, -75, 74, 13, 45, -27, 0x7A, -97, -109, -55, -100, -17, (byte)0xA0, (byte)0xE0, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, (byte)0x83, 83, -103, 97, 23, 43, 4, 0x7E, -70, 0x77, -42, 38, (byte)0xE1, 105, 20, 99, 85, 33, 12, 0x7D};
        AESLightEngine.rcon = new int[]{1, 2, 4, 8, 16, 0x20, 0x40, 0x80, 27, 54, 108, 0xD8, 0xAB, 77, 0x9A, 0x2F, 94, 0xBC, 99, 0xC6, 0x97, 53, 106, 0xD4, 0xB3, 0x7D, 0xFA, 0xEF, 0xC5, 0x91};
    }

    private static int FFmulX(int v) {
    }

    private static int FFmulX2(int v) {
    }

    private void decryptBlock(int[][] arr2_v) {
    }

    private void encryptBlock(int[][] arr2_v) {
        int v = this.C0 ^ arr2_v[0][0];
        int v1 = this.C1 ^ arr2_v[0][1];
        int v2 = this.C2 ^ arr2_v[0][2];
        int v3 = this.C3 ^ arr2_v[0][3];
        int v4 = v2;
        int v5 = v1;
        int v6 = v;
        int v7;
        for(v7 = 1; v7 < this.ROUNDS - 1; v7 += 2) {
            int v8 = AESLightEngine.mcol(AESLightEngine.S[v3 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v6 & 0xFF] & 0xFF ^ (AESLightEngine.S[v5 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v4 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7][0];
            int v9 = AESLightEngine.mcol(AESLightEngine.S[v6 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v5 & 0xFF] & 0xFF ^ (AESLightEngine.S[v4 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v3 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7][1];
            int v10 = AESLightEngine.mcol(AESLightEngine.S[v5 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v4 & 0xFF] & 0xFF ^ (AESLightEngine.S[v3 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v6 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7][2];
            int v11 = arr2_v[v7][3] ^ AESLightEngine.mcol((AESLightEngine.S[v6 >> 8 & 0xFF] & 0xFF) << 8 ^ AESLightEngine.S[v3 & 0xFF] & 0xFF ^ (AESLightEngine.S[v5 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v4 >> 24 & 0xFF] << 24);
            v6 = AESLightEngine.mcol(AESLightEngine.S[v11 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v8 & 0xFF] & 0xFF ^ (AESLightEngine.S[v9 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v10 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7 + 1][0];
            v5 = AESLightEngine.mcol(AESLightEngine.S[v8 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v9 & 0xFF] & 0xFF ^ (AESLightEngine.S[v10 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v11 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7 + 1][1];
            v4 = AESLightEngine.mcol(AESLightEngine.S[v9 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v10 & 0xFF] & 0xFF ^ (AESLightEngine.S[v11 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v8 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7 + 1][2];
            v3 = AESLightEngine.mcol(AESLightEngine.S[v11 & 0xFF] & 0xFF ^ (AESLightEngine.S[v8 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v9 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v10 >> 24 & 0xFF] << 24) ^ arr2_v[v7 + 1][3];
        }
        int v12 = AESLightEngine.mcol(AESLightEngine.S[v3 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v6 & 0xFF] & 0xFF ^ (AESLightEngine.S[v5 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v4 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7][0];
        int v13 = AESLightEngine.mcol(AESLightEngine.S[v6 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v5 & 0xFF] & 0xFF ^ (AESLightEngine.S[v4 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v3 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7][1];
        int v14 = AESLightEngine.mcol(AESLightEngine.S[v5 >> 24 & 0xFF] << 24 ^ (AESLightEngine.S[v4 & 0xFF] & 0xFF ^ (AESLightEngine.S[v3 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v6 >> 16 & 0xFF] & 0xFF) << 16)) ^ arr2_v[v7][2];
        int v15 = arr2_v[v7][3] ^ AESLightEngine.mcol((AESLightEngine.S[v6 >> 8 & 0xFF] & 0xFF) << 8 ^ AESLightEngine.S[v3 & 0xFF] & 0xFF ^ (AESLightEngine.S[v5 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v4 >> 24 & 0xFF] << 24);
        this.C0 = arr2_v[v7 + 1][0] ^ (AESLightEngine.S[v12 & 0xFF] & 0xFF ^ (AESLightEngine.S[v13 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v14 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v15 >> 24 & 0xFF] << 24);
        this.C1 = AESLightEngine.S[v13 & 0xFF] & 0xFF ^ (AESLightEngine.S[v14 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v15 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v12 >> 24 & 0xFF] << 24 ^ arr2_v[v7 + 1][1];
        this.C2 = AESLightEngine.S[v14 & 0xFF] & 0xFF ^ (AESLightEngine.S[v15 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v12 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v13 >> 24 & 0xFF] << 24 ^ arr2_v[v7 + 1][2];
        this.C3 = arr2_v[v7 + 1][3] ^ (AESLightEngine.S[v15 & 0xFF] & 0xFF ^ (AESLightEngine.S[v12 >> 8 & 0xFF] & 0xFF) << 8 ^ (AESLightEngine.S[v13 >> 16 & 0xFF] & 0xFF) << 16 ^ AESLightEngine.S[v14 >> 24 & 0xFF] << 24);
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
        if((cipherParameters0 instanceof KeyParameter)) {
            this.WorkingKey = this.generateWorkingKey(((KeyParameter)cipherParameters0).getKey(), z);
            this.forEncryption = z;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherParameters0.getClass().getName());
    }

    private static int inv_mcol(int v) {
    }

    private static int mcol(int v) {
    }

    private void packBlock(byte[] arr_b, int v) {
        int v1 = v + 1;
        int v2 = this.C0;
        arr_b[v] = (byte)v2;
        int v3 = v1 + 1;
        arr_b[v1] = (byte)(v2 >> 8);
        int v4 = v3 + 1;
        arr_b[v3] = (byte)(v2 >> 16);
        int v5 = v4 + 1;
        arr_b[v4] = (byte)(v2 >> 24);
        int v6 = v5 + 1;
        int v7 = this.C1;
        arr_b[v5] = (byte)v7;
        int v8 = v6 + 1;
        arr_b[v6] = (byte)(v7 >> 8);
        int v9 = v8 + 1;
        arr_b[v8] = (byte)(v7 >> 16);
        int v10 = v9 + 1;
        arr_b[v9] = (byte)(v7 >> 24);
        int v11 = v10 + 1;
        int v12 = this.C2;
        arr_b[v10] = (byte)v12;
        int v13 = v11 + 1;
        arr_b[v11] = (byte)(v12 >> 8);
        int v14 = v13 + 1;
        arr_b[v13] = (byte)(v12 >> 16);
        int v15 = v14 + 1;
        arr_b[v14] = (byte)(v12 >> 24);
        int v16 = v15 + 1;
        int v17 = this.C3;
        arr_b[v15] = (byte)v17;
        int v18 = v16 + 1;
        arr_b[v16] = (byte)(v17 >> 8);
        arr_b[v18] = (byte)(v17 >> 16);
        arr_b[v18 + 1] = (byte)(v17 >> 24);
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        if(this.WorkingKey != null) {
            if(v + 16 <= arr_b.length) {
                if(v1 + 16 <= arr_b1.length) {
                    boolean z = this.forEncryption;
                    this.unpackBlock(arr_b, v);
                    int[][] arr2_v = this.WorkingKey;
                    if(z) {
                        this.encryptBlock(arr2_v);
                    }
                    else {
                        this.decryptBlock(arr2_v);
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

