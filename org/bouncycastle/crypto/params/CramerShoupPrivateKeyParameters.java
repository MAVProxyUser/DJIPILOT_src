package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class CramerShoupPrivateKeyParameters extends CramerShoupKeyParameters {
    private CramerShoupPublicKeyParameters pk;
    private BigInteger x1;
    private BigInteger x2;
    private BigInteger y1;
    private BigInteger y2;
    private BigInteger z;

    public CramerShoupPrivateKeyParameters(CramerShoupParameters cramerShoupParameters0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
    }

    @Override  // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object object0) {
    }

    public CramerShoupPublicKeyParameters getPk() {
    }

    public BigInteger getX1() {
    }

    public BigInteger getX2() {
    }

    public BigInteger getY1() {
    }

    public BigInteger getY2() {
    }

    public BigInteger getZ() {
    }

    @Override  // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return this.x1.hashCode() ^ this.x2.hashCode() ^ this.y1.hashCode() ^ this.y2.hashCode() ^ this.z.hashCode() ^ super.hashCode();
    }

    public void setPk(CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters0) {
    }
}

