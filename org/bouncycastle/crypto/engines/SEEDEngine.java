package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;

public class SEEDEngine implements BlockCipher {
    private final int BLOCK_SIZE;
    private static final int[] KC;
    private static final int[] SS0;
    private static final int[] SS1;
    private static final int[] SS2;
    private static final int[] SS3;
    private boolean forEncryption;
    private int[] wKey;

    static {
    }

    private long F(int v, int v1, long v2) {
    }

    private int G(int v) {
    }

    private long bytesToLong(byte[] arr_b, int v) {
    }

    private int[] createWorkingKey(byte[] arr_b) {
    }

    private int extractW0(long v) {
    }

    private int extractW1(long v) {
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

    private void longToBytes(byte[] arr_b, int v, long v1) {
    }

    private int phaseCalc1(int v, int v1, int v2, int v3) {
    }

    private int phaseCalc2(int v, int v1, int v2, int v3) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private long rotateLeft8(long v) {
    }

    private long rotateRight8(long v) {
    }
}

