package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {
    private BigInteger c;
    private BigInteger d;
    private BigInteger h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    @Override  // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object object0) {
    }

    public BigInteger getC() {
        return this.c;
    }

    public BigInteger getD() {
    }

    public BigInteger getH() {
    }

    @Override  // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
    }
}

