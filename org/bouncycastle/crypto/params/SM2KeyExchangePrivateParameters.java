package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.ec.ECPoint;

public class SM2KeyExchangePrivateParameters implements CipherParameters {
    private final ECPrivateKeyParameters ephemeralPrivateKey;
    private final ECPoint ephemeralPublicPoint;
    private final boolean initiator;
    private final ECPrivateKeyParameters staticPrivateKey;
    private final ECPoint staticPublicPoint;

    public SM2KeyExchangePrivateParameters(boolean z, ECPrivateKeyParameters eCPrivateKeyParameters0, ECPrivateKeyParameters eCPrivateKeyParameters1) {
    }

    public ECPrivateKeyParameters getEphemeralPrivateKey() {
    }

    public ECPoint getEphemeralPublicPoint() {
    }

    public ECPrivateKeyParameters getStaticPrivateKey() {
    }

    public ECPoint getStaticPublicPoint() {
    }

    public boolean isInitiator() {
    }
}

