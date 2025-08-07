package org.bouncycastle.crypto.prng.drbg;

public interface SP80090DRBG {
    int generate(byte[] arg1, byte[] arg2, boolean arg3);

    int getBlockSize();

    void reseed(byte[] arg1);
}

