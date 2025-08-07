package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECCurve.AbstractFp;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;

public class SecP521R1Curve extends AbstractFp {
    private static final int SecP521R1_DEFAULT_COORDS;
    protected SecP521R1Point infinity;
    public static final BigInteger q;

    static {
    }

    public SecP521R1Curve() {
        super(SecP521R1Curve.q);
        this.infinity = new SecP521R1Point(this, null, null);
        this.a = this.fromBigInteger(new BigInteger(1, new byte[]{1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -4}));
        this.b = this.fromBigInteger(new BigInteger(1, new byte[]{0, 81, -107, 62, -71, 97, (byte)0x8E, 28, -102, 0x1F, -110, -102, 33, (byte)0xA0, -74, (byte)0x85, 0x40, -18, -94, -38, 0x72, 91, -103, -77, 21, -13, -72, -76, (byte)0x89, (byte)0x91, (byte)0x8E, -15, 9, (byte)0xE1, 86, 25, 57, 81, -20, 0x7E, -109, 0x7B, 22, 82, (byte)0xC0, -67, 59, (byte)0xB1, -65, 7, 53, 0x73, -33, -120, 61, 44, 52, -15, -17, 69, 0x1F, -44, 107, 80, 0x3F, 0}));
        this.order = new BigInteger(1, new byte[]{1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -6, 81, (byte)0x86, (byte)0x87, (byte)0x83, -65, 0x2F, -106, 107, 0x7F, -52, 1, 72, -9, 9, -91, (byte)0xD0, 59, -75, -55, -72, (byte)0x89, -100, 71, -82, -69, 0x6F, -73, 30, (byte)0x91, 56, 100, 9});
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECCurve cloneCurve() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
        return new SecP521R1Point(this, eCFieldElement0, eCFieldElement1, arr_eCFieldElement, z);
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public int getFieldSize() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
    }

    @Override  // org.bouncycastle.math.ec.ECCurve
    public boolean supportsCoordinateSystem(int v) {
    }
}

