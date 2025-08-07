package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractF2m;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;

public class SecT571R1Curve extends AbstractF2m {
    static final SecT571FieldElement SecT571R1_B;
    static final SecT571FieldElement SecT571R1_B_SQRT;
    private static final int SecT571R1_DEFAULT_COORDS;
    protected SecT571R1Point infinity;

    static {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECCurve cloneCurve() {
        return new SecT571R1Curve();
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
        return 5;
    }

    public int getK3() {
    }

    public int getM() {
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

