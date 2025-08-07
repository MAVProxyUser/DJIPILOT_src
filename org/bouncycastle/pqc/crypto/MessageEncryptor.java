package org.bouncycastle.pqc.crypto;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;

public interface MessageEncryptor {
    void init(boolean arg1, CipherParameters arg2);

    byte[] messageDecrypt(byte[] arg1) throws InvalidCipherTextException;

    byte[] messageEncrypt(byte[] arg1);
}

