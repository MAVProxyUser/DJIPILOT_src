package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;

public class CamelliaEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private static final int MASK8;
    private static final int[] SBOX1_1110;
    private static final int[] SBOX2_0222;
    private static final int[] SBOX3_3033;
    private static final int[] SBOX4_4404;
    private static final int[] SIGMA;
    private boolean _keyIs128;
    private boolean initialised;
    private int[] ke;
    private int[] kw;
    private int[] state;
    private int[] subkey;

    static {
    }

    private int bytes2int(byte[] arr_b, int v) {
    }

    private void camelliaF2(int[] arr_v, int[] arr_v1, int v) {
        int v1 = arr_v[0] ^ arr_v1[v];
        int v2 = CamelliaEngine.SBOX1_1110[v1 >>> 24 & 0xFF] ^ (CamelliaEngine.SBOX4_4404[v1 & 0xFF] ^ CamelliaEngine.SBOX3_3033[v1 >>> 8 & 0xFF] ^ CamelliaEngine.SBOX2_0222[v1 >>> 16 & 0xFF]);
        int v3 = arr_v[1] ^ arr_v1[v + 1];
        int v4 = CamelliaEngine.SBOX4_4404[v3 >>> 8 & 0xFF] ^ CamelliaEngine.SBOX1_1110[v3 & 0xFF] ^ CamelliaEngine.SBOX3_3033[v3 >>> 16 & 0xFF] ^ CamelliaEngine.SBOX2_0222[v3 >>> 24 & 0xFF] ^ v2;
        arr_v[2] ^= v4;
        arr_v[3] ^= CamelliaEngine.rightRotate(v2, 8) ^ v4;
        int v5 = arr_v[2] ^ arr_v1[v + 2];
        int v6 = CamelliaEngine.SBOX1_1110[v5 >>> 24 & 0xFF] ^ (CamelliaEngine.SBOX4_4404[v5 & 0xFF] ^ CamelliaEngine.SBOX3_3033[v5 >>> 8 & 0xFF] ^ CamelliaEngine.SBOX2_0222[v5 >>> 16 & 0xFF]);
        int v7 = arr_v1[v + 3] ^ arr_v[3];
        int v8 = CamelliaEngine.SBOX2_0222[v7 >>> 24 & 0xFF] ^ (CamelliaEngine.SBOX1_1110[v7 & 0xFF] ^ CamelliaEngine.SBOX4_4404[v7 >>> 8 & 0xFF] ^ CamelliaEngine.SBOX3_3033[v7 >>> 16 & 0xFF]) ^ v6;
        arr_v[0] ^= v8;
        arr_v[1] ^= v8 ^ CamelliaEngine.rightRotate(v6, 8);
    }

    private void camelliaFLs(int[] arr_v, int[] arr_v1, int v) {
    }

    private static void decroldq(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    private static void decroldqo32(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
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

    private void int2bytes(int v, byte[] arr_b, int v1) {
    }

    private static int leftRotate(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    private int processBlock128(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int processBlock192or256(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private static int rightRotate(int v, int v1) {
    }

    private static void roldq(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    private static void roldqo32(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    private void setKey(boolean z, byte[] arr_b) {
    }
}

