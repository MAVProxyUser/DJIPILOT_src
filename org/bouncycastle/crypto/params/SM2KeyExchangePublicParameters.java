package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class SM2KeyExchangePublicParameters implements CipherParameters {
    private ECPublicKeyParameters ephemeralPublicKey;
    private ECPublicKeyParameters staticPublicKey;

    public SM2KeyExchangePublicParameters(ECPublicKeyParameters eCPublicKeyParameters0, ECPublicKeyParameters eCPublicKeyParameters1) {
    }

    public ECPublicKeyParameters getEphemeralPublicKey() {
    }

    public ECPublicKeyParameters getStaticPublicKey() {
    }
}

