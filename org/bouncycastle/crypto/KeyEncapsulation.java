package org.bouncycastle.crypto;

public interface KeyEncapsulation {
    CipherParameters decrypt(byte[] arg1, int arg2, int arg3, int arg4);

    CipherParameters encrypt(byte[] arg1, int arg2, int arg3);

    void init(CipherParameters arg1);
}

