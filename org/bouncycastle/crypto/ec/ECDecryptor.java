package org.bouncycastle.crypto.ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.ec.ECPoint;

public interface ECDecryptor {
    ECPoint decrypt(ECPair arg1);

    void init(CipherParameters arg1);
}

