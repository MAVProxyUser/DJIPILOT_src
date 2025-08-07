package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamBlockCipher;

public class CFBBlockCipher extends StreamBlockCipher {
    private byte[] IV;
    private int blockSize;
    private int byteCount;
    private byte[] cfbOutV;
    private byte[] cfbV;
    private BlockCipher cipher;
    private boolean encrypting;
    private byte[] inBuf;

    public CFBBlockCipher(BlockCipher blockCipher0, int v) {
    }

    @Override  // org.bouncycastle.crypto.StreamBlockCipher
    public byte calculateByte(byte b) throws DataLengthException, IllegalStateException {
    }

    public int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    private byte decryptByte(byte b) {
    }

    public int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        this.processBytes(arr_b, v, this.blockSize, arr_b1, v1);
        return this.blockSize;
    }

    private byte encryptByte(byte b) {
        if(this.byteCount == 0) {
            this.cipher.processBlock(this.cfbV, 0, this.cfbOutV, 0);
        }
        int v = this.byteCount;
        byte b1 = (byte)(b ^ this.cfbOutV[v]);
        this.byteCount = v + 1;
        this.inBuf[v] = b1;
        int v1 = this.blockSize;
        if(this.byteCount == v1) {
            this.byteCount = 0;
            System.arraycopy(this.cfbV, v1, this.cfbV, 0, this.cfbV.length - v1);
            System.arraycopy(this.inBuf, 0, this.cfbV, this.cfbV.length - this.blockSize, this.blockSize);
        }
        return b1;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher, org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/CFB" + this.blockSize * 8;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    public byte[] getCurrentIV() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher, org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        this.processBytes(arr_b, v, this.blockSize, arr_b1, v1);
        return this.blockSize;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher, org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }
}

