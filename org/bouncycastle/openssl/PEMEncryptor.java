package org.bouncycastle.openssl;

public interface PEMEncryptor {
    byte[] encrypt(byte[] arg1) throws PEMException;

    String getAlgorithm();

    byte[] getIV();
}

