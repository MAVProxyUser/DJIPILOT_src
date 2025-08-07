package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.util.Pack;

public class SM4Engine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private static final int[] CK;
    private static final int[] FK;
    private static final byte[] Sbox;
    private final int[] X;
    private int[] rk;

    static {
        SM4Engine.Sbox = new byte[]{-42, (byte)0x90, -23, -2, -52, (byte)0xE1, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 0x76, 42, -66, 4, -61, -86, 68, 19, 38, 73, (byte)0x86, 6, -103, -100, 66, 80, -12, (byte)0x91, -17, -104, 0x7A, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, (byte)0x80, -33, -108, -6, 0x75, (byte)0x8F, 0x3F, -90, 71, 7, -89, -4, -13, 0x73, 23, -70, (byte)0x83, 89, 60, 25, -26, (byte)0x85, 0x4F, -88, 104, 107, (byte)0x81, -78, 0x71, 100, -38, (byte)0x8B, -8, -21, 15, 75, 0x70, 86, -99, 53, 30, 36, 14, 94, 99, 88, (byte)0xD1, -94, 37, 34, 0x7C, 59, 1, 33, 120, (byte)0x87, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, (byte)0xA0, -60, -56, -98, -22, -65, (byte)0x8A, -46, 0x40, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, (byte)0xA1, (byte)0xE0, -82, 93, -92, -101, 52, 26, 85, -83, -109, 50, 0x30, -11, (byte)0x8C, (byte)0xB1, -29, 29, -10, -30, 46, (byte)0x82, 102, -54, 0x60, (byte)0xC0, 41, 35, -85, 13, 83, 78, 0x6F, -43, -37, 55, 69, -34, -3, (byte)0x8E, 0x2F, 3, -1, 106, 0x72, 109, 108, 91, 81, (byte)0x8D, 27, -81, -110, -69, -35, -68, 0x7F, 17, -39, 92, 65, 0x1F, 16, 90, -40, 10, (byte)0xC1, 49, -120, -91, -51, 0x7B, -67, 45, 0x74, (byte)0xD0, 18, -72, -27, -76, -80, (byte)0x89, 105, -105, 74, 12, -106, 0x77, 0x7E, 101, -71, -15, 9, -59, 110, -58, (byte)0x84, 24, -16, 0x7D, -20, 58, -36, 77, 0x20, 0x79, -18, 0x5F, 62, -41, -53, 57, 72};
        SM4Engine.CK = new int[]{0x70E15, 472066609, 0x383F464D, 0x545B6269, 0x70777E85, 0x8C939AA1, 0xA8AFB6BD, 0xC4CBD2D9, 0xE0E7EEF5, 0xFC030A11, 0x181F262D, 0x343B4249, 1347903077, 1819507329, -2003855715, 0xA4ABB2B9, -1060647211, 0xDCE3EAF1, 0xF8FF060D, 0x141B2229, 0x30373E45, 1280531041, 0x686F767D, -2071227751, 0xA0A7AEB5, 0xBCC3CAD1, 0xD8DFE6ED, 0xF4FB0209, 269950501, 0x2C333A41, 1213159005, 0x646B7279};
        SM4Engine.FK = new int[]{-1548633402, 0x56AA3350, 0x677D9197, 0xB27022DC};
    }

    private int F0(int[] arr_v, int v) {
    }

    private int F1(int[] arr_v, int v) {
    }

    private int F2(int[] arr_v, int v) {
    }

    private int F3(int[] arr_v, int v) {
    }

    private int L(int v) {
    }

    private int L_ap(int v) {
    }

    private void R(int[] arr_v, int v) {
    }

    private int T(int v) {
    }

    private int T_ap(int v) {
        return this.L_ap(this.tau(v));
    }

    private int[] expandKey(boolean z, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        if(this.rk != null) {
            if(v + 16 <= arr_b.length) {
                if(v1 + 16 <= arr_b1.length) {
                    this.X[0] = Pack.bigEndianToInt(arr_b, v);
                    this.X[1] = Pack.bigEndianToInt(arr_b, v + 4);
                    this.X[2] = Pack.bigEndianToInt(arr_b, v + 8);
                    this.X[3] = Pack.bigEndianToInt(arr_b, v + 12);
                    for(int v2 = 0; v2 < 0x20; v2 += 4) {
                        this.X[0] = this.F0(this.X, this.rk[v2]);
                        this.X[1] = this.F1(this.X, this.rk[v2 + 1]);
                        this.X[2] = this.F2(this.X, this.rk[v2 + 2]);
                        this.X[3] = this.F3(this.X, this.rk[v2 + 3]);
                    }
                    this.R(this.X, 0);
                    Pack.intToBigEndian(this.X[0], arr_b1, v1);
                    Pack.intToBigEndian(this.X[1], arr_b1, v1 + 4);
                    Pack.intToBigEndian(this.X[2], arr_b1, v1 + 8);
                    Pack.intToBigEndian(this.X[3], arr_b1, v1 + 12);
                    return 16;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("SM4 not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private int rotateLeft(int v, int v1) {
    }

    private int tau(int v) {
    }
}

