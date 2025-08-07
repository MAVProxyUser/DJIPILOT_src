package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPrivateKey;

public interface ElGamalPrivateKey extends DHPrivateKey, ElGamalKey {
    @Override  // javax.crypto.interfaces.DHPrivateKey
    BigInteger getX();
}

