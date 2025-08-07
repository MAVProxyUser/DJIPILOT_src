package org.bouncycastle.crypto.engines;

import java.util.Hashtable;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class GOST28147Engine implements BlockCipher {
    protected static final int BLOCK_SIZE;
    private static byte[] DSbox_A;
    private static byte[] DSbox_Test;
    private static byte[] ESbox_A;
    private static byte[] ESbox_B;
    private static byte[] ESbox_C;
    private static byte[] ESbox_D;
    private static byte[] ESbox_Test;
    private byte[] S;
    private static byte[] Sbox_Default;
    private boolean forEncryption;
    private static Hashtable sBoxes;
    private int[] workingKey;

    static {
    }

    private void GOST28147Func(int[] arr_v, byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int v11;
        int v10;
        int v2 = this.bytesToint(arr_b, v);
        int v3 = this.bytesToint(arr_b, v + 4);
        int v4 = 7;
        if(this.forEncryption) {
            int v5 = v3;
            int v6 = 0;
            while(v6 < 3) {
                int v7 = v5;
                int v8 = 0;
                while(v8 < 8) {
                    int v9 = v7 ^ this.GOST28147_mainStep(v2, arr_v[v8]);
                    ++v8;
                    v7 = v2;
                    v2 = v9;
                }
                ++v6;
                v5 = v7;
            }
            v10 = v5;
            v11 = v2;
            while(v4 > 0) {
                int v12 = v10 ^ this.GOST28147_mainStep(v11, arr_v[v4]);
                --v4;
                int v13 = v11;
                v11 = v12;
                v10 = v13;
            }
        }
        else {
            int v14 = v3;
            int v15 = 0;
            while(v15 < 8) {
                int v16 = v14 ^ this.GOST28147_mainStep(v2, arr_v[v15]);
                ++v15;
                int v17 = v2;
                v2 = v16;
                v14 = v17;
            }
            int v18 = v14;
            v11 = v2;
            int v19 = 0;
            while(v19 < 3) {
                int v20 = v18;
                int v21 = v11;
                int v22 = 7;
                while(v22 >= 0 && (v19 != 2 || v22 != 0)) {
                    int v23 = v20 ^ this.GOST28147_mainStep(v21, arr_v[v22]);
                    --v22;
                    v20 = v21;
                    v21 = v23;
                }
                ++v19;
                v11 = v21;
                v18 = v20;
            }
            v10 = v18;
        }
        int v24 = this.GOST28147_mainStep(v11, arr_v[0]) ^ v10;
        this.intTobytes(v11, arr_b1, v1);
        this.intTobytes(v24, arr_b1, v1 + 4);
    }

    private int GOST28147_mainStep(int v, int v1) {
    }

    private static void addSBox(String s, byte[] arr_b) {
    }

    private int bytesToint(byte[] arr_b, int v) {
    }

    private int[] generateWorkingKey(boolean z, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    public static byte[] getSBox(String s) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private void intTobytes(int v, byte[] arr_b, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

