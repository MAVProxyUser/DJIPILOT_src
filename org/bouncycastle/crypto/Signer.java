package org.bouncycastle.crypto;

public interface Signer {
    byte[] generateSignature() throws CryptoException, DataLengthException;

    void init(boolean arg1, CipherParameters arg2);

    void reset();

    void update(byte arg1);

    void update(byte[] arg1, int arg2, int arg3);

    boolean verifySignature(byte[] arg1);
}

