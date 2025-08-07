package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class ElGamalParameters implements CipherParameters {
    private BigInteger g;
    private int l;
    private BigInteger p;

    public ElGamalParameters(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public ElGamalParameters(BigInteger bigInteger0, BigInteger bigInteger1, int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BigInteger getG() {
        return this.g;
    }

    public int getL() {
    }

    public BigInteger getP() {
    }

    @Override
    public int hashCode() {
    }
}

