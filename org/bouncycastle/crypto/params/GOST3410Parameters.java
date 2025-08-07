package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class GOST3410Parameters implements CipherParameters {
    private BigInteger a;
    private BigInteger p;
    private BigInteger q;
    private GOST3410ValidationParameters validation;

    public GOST3410Parameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    public GOST3410Parameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, GOST3410ValidationParameters gOST3410ValidationParameters0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BigInteger getA() {
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
        return this.q;
    }

    public GOST3410ValidationParameters getValidationParameters() {
    }

    @Override
    public int hashCode() {
    }
}

