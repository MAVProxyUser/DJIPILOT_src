package org.bouncycastle.pqc.crypto;

import org.bouncycastle.crypto.CipherParameters;

public interface MessageSigner {
    byte[] generateSignature(byte[] arg1);

    void init(boolean arg1, CipherParameters arg2);

    boolean verifySignature(byte[] arg1, byte[] arg2);
}

