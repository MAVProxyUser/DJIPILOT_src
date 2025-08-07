package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractF2m;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;

public class SecT163K1Curve extends AbstractF2m {
    private static final int SecT163K1_DEFAULT_COORDS;
    protected SecT163K1Point infinity;

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECCurve cloneCurve() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECMultiplier createDefaultMultiplier() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public int getFieldSize() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint getInfinity() {
    }

    public int getK1() {
    }

    public int getK2() {
        return 6;
    }

    public int getK3() {
    }

    public int getM() {
        return 0xA3;
    }

    @Override  // org.bouncycastle.math.ec.ECCurve$AbstractF2m
    public boolean isKoblitz() {
    }

    public boolean isTrinomial() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public boolean supportsCoordinateSystem(int v) {
    }
}

