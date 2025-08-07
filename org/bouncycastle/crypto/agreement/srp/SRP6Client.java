package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

public class SRP6Client {
    protected BigInteger A;
    protected BigInteger B;
    protected BigInteger Key;
    protected BigInteger M1;
    protected BigInteger M2;
    protected BigInteger N;
    protected BigInteger S;
    protected BigInteger a;
    protected Digest digest;
    protected BigInteger g;
    protected SecureRandom random;
    protected BigInteger u;
    protected BigInteger x;

    public BigInteger calculateClientEvidenceMessage() throws CryptoException {
    }

    private BigInteger calculateS() {
    }

    public BigInteger calculateSecret(BigInteger bigInteger0) throws CryptoException {
    }

    public BigInteger calculateSessionKey() throws CryptoException {
    }

    public BigInteger generateClientCredentials(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public void init(BigInteger bigInteger0, BigInteger bigInteger1, Digest digest0, SecureRandom secureRandom0) {
    }

    public void init(SRP6GroupParameters sRP6GroupParameters0, Digest digest0, SecureRandom secureRandom0) {
    }

    protected BigInteger selectPrivateValue() {
    }

    public boolean verifyServerEvidenceMessage(BigInteger bigInteger0) throws CryptoException {
    }
}

