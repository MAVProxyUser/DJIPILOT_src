package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class CamelliaLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private static final int MASK8;
    private static final byte[] SBOX1;
    private static final int[] SIGMA;
    private boolean _keyis128;
    private boolean initialized;
    private int[] ke;
    private int[] kw;
    private int[] state;
    private int[] subkey;

    static {
    }

    private int bytes2int(byte[] arr_b, int v) {
    }

    private void camelliaF2(int[] arr_v, int[] arr_v1, int v) {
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
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private void int2bytes(int v, byte[] arr_b, int v1) {
        for(int v2 = 0; v2 < 4; ++v2) {
            arr_b[3 - v2 + v1] = (byte)v;
            v >>>= 8;
        }
    }

    private byte lRot8(byte b, int v) {
    }

    private static int leftRotate(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws IllegalStateException {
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

    private int sbox2(int v) {
    }

    private int sbox3(int v) {
    }

    private int sbox4(int v) {
    }

    private void setKey(boolean z, byte[] arr_b) {
    }
}

