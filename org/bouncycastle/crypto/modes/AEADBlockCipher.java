package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;

public interface AEADBlockCipher {
    int doFinal(byte[] arg1, int arg2) throws IllegalStateException, InvalidCipherTextException;

    String getAlgorithmName();

    byte[] getMac();

    int getOutputSize(int arg1);

    BlockCipher getUnderlyingCipher();

    int getUpdateOutputSize(int arg1);

    void init(boolean arg1, CipherParameters arg2) throws IllegalArgumentException;

    void processAADByte(byte arg1);

    void processAADBytes(byte[] arg1, int arg2, int arg3);

    int processByte(byte arg1, byte[] arg2, int arg3) throws DataLengthException;

    int processBytes(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5) throws DataLengthException;

    void reset();
}

