package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;

public class DHAgreement {
    private static final BigInteger ONE;
    private DHParameters dhParams;
    private DHPrivateKeyParameters key;
    private BigInteger privateValue;
    private SecureRandom random;

    static {
    }

    public BigInteger calculateAgreement(DHPublicKeyParameters dHPublicKeyParameters0, BigInteger bigInteger0) {
        if(dHPublicKeyParameters0.getParameters().equals(this.dhParams)) {
            BigInteger bigInteger1 = this.dhParams.getP();
            BigInteger bigInteger2 = dHPublicKeyParameters0.getY().modPow(this.privateValue, bigInteger1);
            if(bigInteger2.compareTo(DHAgreement.ONE) != 0) {
                return bigInteger0.modPow(this.key.getX(), bigInteger1).multiply(bigInteger2).mod(bigInteger1);
            }
            throw new IllegalStateException("Shared key can\'t be 1");
        }
        throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
    }

    public BigInteger calculateMessage() {
    }

    public void init(CipherParameters cipherParameters0) {
    }
}

