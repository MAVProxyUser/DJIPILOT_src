package org.bouncycastle.crypto;

public interface SignerWithRecovery extends Signer {
    byte[] getRecoveredMessage();

    boolean hasFullMessage();

    void updateWithRecoveredMessage(byte[] arg1) throws InvalidCipherTextException;
}

