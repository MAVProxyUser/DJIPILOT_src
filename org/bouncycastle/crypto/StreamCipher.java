package org.bouncycastle.crypto;

public interface StreamCipher {
    String getAlgorithmName();

    void init(boolean arg1, CipherParameters arg2) throws IllegalArgumentException;

    int processBytes(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5) throws DataLengthException;

    void reset();

    byte returnByte(byte arg1);
}

