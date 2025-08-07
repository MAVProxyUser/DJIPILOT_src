package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Arrays;

public class CBCBlockCipher implements BlockCipher {
    private byte[] IV;
    private int blockSize;
    private byte[] cbcNextV;
    private byte[] cbcV;
    private BlockCipher cipher;
    private boolean encrypting;

    public CBCBlockCipher(BlockCipher blockCipher0) {
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    public BlockCipher getUnderlyingCipher() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        return this.encrypting ? this.encryptBlock(arr_b, v, arr_b1, v1) : this.decryptBlock(arr_b, v, arr_b1, v1);
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        System.arraycopy(this.IV, 0, this.cbcV, 0, this.IV.length);
        Arrays.fill(this.cbcNextV, 0);
        this.cipher.reset();
    }
}

