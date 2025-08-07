package org.bouncycastle.openssl;

public interface PEMDecryptor {
    byte[] decrypt(byte[] arg1, byte[] arg2) throws PEMException;
}

