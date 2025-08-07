package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class MQVPrivateParameters implements CipherParameters {
    private ECPrivateKeyParameters ephemeralPrivateKey;
    private ECPublicKeyParameters ephemeralPublicKey;
    private ECPrivateKeyParameters staticPrivateKey;

    public MQVPrivateParameters(ECPrivateKeyParameters eCPrivateKeyParameters0, ECPrivateKeyParameters eCPrivateKeyParameters1) {
    }

    public MQVPrivateParameters(ECPrivateKeyParameters eCPrivateKeyParameters0, ECPrivateKeyParameters eCPrivateKeyParameters1, ECPublicKeyParameters eCPublicKeyParameters0) {
    }

    public ECPrivateKeyParameters getEphemeralPrivateKey() {
    }

    public ECPublicKeyParameters getEphemeralPublicKey() {
        return this.ephemeralPublicKey;
    }

    public ECPrivateKeyParameters getStaticPrivateKey() {
        return this.staticPrivateKey;
    }
}

