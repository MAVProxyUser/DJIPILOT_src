package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

public class SRP6VerifierGenerator {
    protected BigInteger N;
    protected Digest digest;
    protected BigInteger g;

    public BigInteger generateVerifier(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
        BigInteger bigInteger0 = SRP6Util.calculateX(this.digest, this.N, arr_b, arr_b1, arr_b2);
        return this.g.modPow(bigInteger0, this.N);
    }

    public void init(BigInteger bigInteger0, BigInteger bigInteger1, Digest digest0) {
    }

    public void init(SRP6GroupParameters sRP6GroupParameters0, Digest digest0) {
    }
}

