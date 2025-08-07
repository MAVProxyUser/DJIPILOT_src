package org.bouncycastle.crypto;

import java.math.BigInteger;

public interface DSA {
    BigInteger[] generateSignature(byte[] arg1);

    void init(boolean arg1, CipherParameters arg2);

    boolean verifySignature(byte[] arg1, BigInteger arg2, BigInteger arg3);
}

