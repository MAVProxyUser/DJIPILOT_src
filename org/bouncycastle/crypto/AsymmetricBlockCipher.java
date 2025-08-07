package org.bouncycastle.crypto;

public interface AsymmetricBlockCipher {
    int getInputBlockSize();

    int getOutputBlockSize();

    void init(boolean arg1, CipherParameters arg2);

    byte[] processBlock(byte[] arg1, int arg2, int arg3) throws InvalidCipherTextException;
}

