package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;

public class CramerShoupParameters implements CipherParameters {
    private Digest H;
    private BigInteger g1;
    private BigInteger g2;
    private BigInteger p;

    public CramerShoupParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, Digest digest0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BigInteger getG1() {
    }

    public BigInteger getG2() {
    }

    public Digest getH() {
    }

    public BigInteger getP() {
    }

    @Override
    public int hashCode() {
    }
}

