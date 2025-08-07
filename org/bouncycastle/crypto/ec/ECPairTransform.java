package org.bouncycastle.crypto.ec;

import org.bouncycastle.crypto.CipherParameters;

public interface ECPairTransform {
    void init(CipherParameters arg1);

    ECPair transform(ECPair arg1);
}

