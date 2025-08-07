package org.bouncycastle.crypto;

import java.math.BigInteger;

public interface BasicAgreement {
    BigInteger calculateAgreement(CipherParameters arg1);

    int getFieldSize();

    void init(CipherParameters arg1);
}

