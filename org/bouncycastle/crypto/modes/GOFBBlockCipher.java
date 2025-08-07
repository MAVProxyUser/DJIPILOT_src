package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamBlockCipher;

public class GOFBBlockCipher extends StreamBlockCipher {
    static final int C1;
    static final int C2;
    private byte[] IV;
    int N3;
    int N4;
    private final int blockSize;
    private int byteCount;
    private final BlockCipher cipher;
    boolean firstStep;
    private byte[] ofbOutV;
    private byte[] ofbV;

    public GOFBBlockCipher(BlockCipher blockCipher0) {
    }

    private int bytesToint(byte[] arr_b, int v) {
        return (arr_b[v + 3] << 24 & 0xFF000000) + (arr_b[v + 2] << 16 & 0xFF0000) + (arr_b[v + 1] << 8 & 0xFF00) + (arr_b[v] & 0xFF);
    }

    @Override  // org.bouncycastle.crypto.StreamBlockCipher
    public byte calculateByte(byte b) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher, org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher, org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void intTobytes(int v, byte[] arr_b, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher, org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }
}

