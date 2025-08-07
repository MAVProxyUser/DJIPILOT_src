package org.bouncycastle.crypto;

public interface DerivationFunction {
    int generateBytes(byte[] arg1, int arg2, int arg3) throws DataLengthException, IllegalArgumentException;

    void init(DerivationParameters arg1);
}

