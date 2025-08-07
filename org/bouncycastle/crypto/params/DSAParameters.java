package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class DSAParameters implements CipherParameters {
    private BigInteger g;
    private BigInteger p;
    private BigInteger q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    public DSAParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, DSAValidationParameters dSAValidationParameters0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BigInteger getG() {
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    @Override
    public int hashCode() {
    }
}

