package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class MixedNafR2LMultiplier extends AbstractECMultiplier {
    protected int additionCoord;
    protected int doublingCoord;

    public MixedNafR2LMultiplier() {
    }

    public MixedNafR2LMultiplier(int v, int v1) {
        this.additionCoord = v;
        this.doublingCoord = v1;
    }

    protected ECCurve configureCurve(ECCurve eCCurve0, int v) {
        if(eCCurve0.getCoordinateSystem() == v) {
            return eCCurve0;
        }
        if(eCCurve0.supportsCoordinateSystem(v)) {
            return eCCurve0.configure().setCoordinateSystem(v).create();
        }
        throw new IllegalArgumentException("Coordinate system " + v + " not supported by this curve");
    }

    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
    }
}

