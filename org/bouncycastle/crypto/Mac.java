package org.bouncycastle.crypto;

public interface Mac {
    int doFinal(byte[] arg1, int arg2) throws DataLengthException, IllegalStateException;

    String getAlgorithmName();

    int getMacSize();

    void init(CipherParameters arg1) throws IllegalArgumentException;

    void reset();

    void update(byte arg1) throws IllegalStateException;

    void update(byte[] arg1, int arg2, int arg3) throws DataLengthException, IllegalStateException;
}

