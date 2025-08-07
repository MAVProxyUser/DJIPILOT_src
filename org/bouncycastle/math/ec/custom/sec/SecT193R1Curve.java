package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractF2m;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.encoders.Hex;

public class SecT193R1Curve extends AbstractF2m {
    private static final int SecT193R1_DEFAULT_COORDS;
    protected SecT193R1Point infinity;

    public SecT193R1Curve() {
        super(0xC1, 15, 0, 0);
        this.infinity = new SecT193R1Point(this, null, null);
        this.a = this.fromBigInteger(new BigInteger(1, Hex.decode("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.b = this.fromBigInteger(new BigInteger(1, Hex.decode("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.order = new BigInteger(1, Hex.decode("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.cofactor = BigInteger.valueOf(2L);
        this.coord = 6;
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

