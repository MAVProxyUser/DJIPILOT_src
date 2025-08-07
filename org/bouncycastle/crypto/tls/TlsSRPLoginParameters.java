package org.bouncycastle.crypto.tls;

import java.math.BigInteger;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

public class TlsSRPLoginParameters {
    protected SRP6GroupParameters group;
    protected byte[] salt;
    protected BigInteger verifier;

    public TlsSRPLoginParameters(SRP6GroupParameters sRP6GroupParameters0, BigInteger bigInteger0, byte[] arr_b) {
        this.group = sRP6GroupParameters0;
        this.verifier = bigInteger0;
        this.salt = arr_b;
    }

    public SRP6GroupParameters getGroup() {
    }

    public byte[] getSalt() {
    }

    public BigInteger getVerifier() {
    }
}

