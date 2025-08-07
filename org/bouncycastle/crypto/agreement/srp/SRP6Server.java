package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

public class SRP6Server {
    protected BigInteger A;
    protected BigInteger B;
    protected BigInteger Key;
    protected BigInteger M1;
    protected BigInteger M2;
    protected BigInteger N;
    protected BigInteger S;
    protected BigInteger b;
    protected Digest digest;
    protected BigInteger g;
    protected SecureRandom random;
    protected BigInteger u;
    protected BigInteger v;

    private BigInteger calculateS() {
        return this.v.modPow(this.u, this.N).multiply(this.A).mod(this.N).modPow(this.b, this.N);
    }

    public BigInteger calculateSecret(BigInteger bigInteger0) throws CryptoException {
    }

    public BigInteger calculateServerEvidenceMessage() throws CryptoException {
    }

    public BigInteger calculateSessionKey() throws CryptoException {
    }

    public BigInteger generateServerCredentials() {
    }

    public void init(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, Digest digest0, SecureRandom secureRandom0) {
    }

    public void init(SRP6GroupParameters sRP6GroupParameters0, BigInteger bigInteger0, Digest digest0, SecureRandom secureRandom0) {
    }

    protected BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.N, this.g, this.random);
    }

    public boolean verifyClientEvidenceMessage(BigInteger bigInteger0) throws CryptoException {
    }
}

