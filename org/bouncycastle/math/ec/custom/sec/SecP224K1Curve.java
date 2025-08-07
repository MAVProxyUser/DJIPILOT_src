package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractFp;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;

public class SecP224K1Curve extends AbstractFp {
    private static final int SECP224K1_DEFAULT_COORDS;
    protected SecP224K1Point infinity;
    public static final BigInteger q;

    static {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECCurve cloneCurve() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger0) {
        return new SecP224K1FieldElement(bigInteger0);
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public int getFieldSize() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint getInfinity() {
    }

    public BigInteger getQ() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public boolean supportsCoordinateSystem(int v) {
        return v == 2;
    }
}

