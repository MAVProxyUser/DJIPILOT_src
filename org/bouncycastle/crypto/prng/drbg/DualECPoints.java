package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.math.ec.ECPoint;

public class DualECPoints {
    private final int cofactor;
    private final ECPoint p;
    private final ECPoint q;
    private final int securityStrength;

    public DualECPoints(int v, ECPoint eCPoint0, ECPoint eCPoint1, int v1) {
    }

    public int getCofactor() {
    }

    public int getMaxOutlen() {
        return (this.p.getCurve().getFieldSize() - (DualECPoints.log2(this.cofactor) + 13)) / 8 * 8;
    }

    public ECPoint getP() {
    }

    public ECPoint getQ() {
    }

    public int getSecurityStrength() {
    }

    public int getSeedLen() {
    }

    private static int log2(int v) {
    }
}

