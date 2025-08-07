package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;

public class ARIAEngine implements BlockCipher {
    protected static final int BLOCK_SIZE;
    private static final byte[][] C;
    private static final byte[] SB1_sbox;
    private static final byte[] SB2_sbox;
    private static final byte[] SB3_sbox;
    private static final byte[] SB4_sbox;
    private byte[][] roundKeys;

    static {
    }

    protected static void A(byte[] arr_b) {
    }

    protected static void FE(byte[] arr_b, byte[] arr_b1) {
    }

    protected static void FO(byte[] arr_b, byte[] arr_b1) {
    }

    protected static byte SB1(byte b) {
    }

    protected static byte SB2(byte b) {
        return ARIAEngine.SB2_sbox[b & 0xFF];
    }

    protected static byte SB3(byte b) {
    }

    protected static byte SB4(byte b) {
    }

    protected static void SL1(byte[] arr_b) {
    }

    protected static void SL2(byte[] arr_b) {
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

    protected static byte[][] keySchedule(boolean z, byte[] arr_b) {
    }

    protected static void keyScheduleRound(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    protected static void reverseKeys(byte[][] arr2_b) {
    }

    protected static void xor(byte[] arr_b, byte[] arr_b1) {
    }
}

