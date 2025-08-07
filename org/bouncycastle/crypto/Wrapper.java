package org.bouncycastle.crypto;

public interface Wrapper {
    String getAlgorithmName();

    void init(boolean arg1, CipherParameters arg2);

    byte[] unwrap(byte[] arg1, int arg2, int arg3) throws InvalidCipherTextException;

    byte[] wrap(byte[] arg1, int arg2, int arg3);
}

