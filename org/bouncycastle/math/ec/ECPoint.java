package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Hashtable;

public abstract class ECPoint {
    public static abstract class AbstractF2m extends ECPoint {
        protected AbstractF2m(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        protected AbstractF2m(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        protected boolean satisfiesCurveEquation() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint scaleX(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint scaleY(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint subtract(ECPoint eCPoint0) {
            return eCPoint0.isInfinity() ? this : this.add(eCPoint0.negate());
        }

        public AbstractF2m tau() {
        }

        public AbstractF2m tauPow(int v) {
        }
    }

    public static abstract class AbstractFp extends ECPoint {
        protected AbstractFp(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        protected AbstractFp(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        protected boolean getCompressionYTilde() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        protected boolean satisfiesCurveEquation() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint subtract(ECPoint eCPoint0) {
        }
    }

    public static class F2m extends AbstractF2m {
        public F2m(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        public F2m(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
        }

        F2m(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint add(ECPoint eCPoint0) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        protected ECPoint detach() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        protected boolean getCompressionYTilde() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECFieldElement getYCoord() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint negate() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint twice() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint twicePlus(ECPoint eCPoint0) {
            if(this.isInfinity()) {
                return eCPoint0;
            }
            if(eCPoint0.isInfinity()) {
                return this.twice();
            }
            ECCurve eCCurve0 = this.getCurve();
            ECFieldElement eCFieldElement0 = this.x;
            if(eCFieldElement0.isZero()) {
                return eCPoint0;
            }
            if(eCCurve0.getCoordinateSystem() != 6) {
                return this.twice().add(eCPoint0);
            }
            ECFieldElement eCFieldElement1 = eCPoint0.x;
            ECFieldElement eCFieldElement2 = eCPoint0.zs[0];
            if(!eCFieldElement1.isZero() && (eCFieldElement2.isOne())) {
                ECFieldElement eCFieldElement3 = this.y;
                ECFieldElement eCFieldElement4 = this.zs[0];
                ECFieldElement eCFieldElement5 = eCPoint0.y;
                ECFieldElement eCFieldElement6 = eCFieldElement0.square();
                ECFieldElement eCFieldElement7 = eCFieldElement3.square();
                ECFieldElement eCFieldElement8 = eCFieldElement4.square();
                ECFieldElement eCFieldElement9 = eCFieldElement3.multiply(eCFieldElement4);
                ECFieldElement eCFieldElement10 = eCCurve0.getA().multiply(eCFieldElement8).add(eCFieldElement7).add(eCFieldElement9);
                ECFieldElement eCFieldElement11 = eCFieldElement5.addOne();
                ECFieldElement eCFieldElement12 = eCCurve0.getA().add(eCFieldElement11).multiply(eCFieldElement8).add(eCFieldElement7).multiplyPlusProduct(eCFieldElement10, eCFieldElement6, eCFieldElement8);
                ECFieldElement eCFieldElement13 = eCFieldElement1.multiply(eCFieldElement8);
                ECFieldElement eCFieldElement14 = eCFieldElement13.add(eCFieldElement10).square();
                if(eCFieldElement14.isZero()) {
                    return eCFieldElement12.isZero() ? eCPoint0.twice() : eCCurve0.getInfinity();
                }
                if(eCFieldElement12.isZero()) {
                    boolean z = this.withCompression;
                    return new F2m(eCCurve0, eCFieldElement12, eCCurve0.getB().sqrt(), z);
                }
                ECFieldElement eCFieldElement15 = eCFieldElement12.square().multiply(eCFieldElement13);
                ECFieldElement eCFieldElement16 = eCFieldElement12.multiply(eCFieldElement14).multiply(eCFieldElement8);
                return new F2m(eCCurve0, eCFieldElement15, eCFieldElement12.add(eCFieldElement14).square().multiplyPlusProduct(eCFieldElement10, eCFieldElement11, eCFieldElement16), new ECFieldElement[]{eCFieldElement16}, this.withCompression);
            }
            return this.twice().add(eCPoint0);
        }
    }

    public static class Fp extends AbstractFp {
        public Fp(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        public Fp(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
            super(eCCurve0, eCFieldElement0, eCFieldElement1);
            if((eCFieldElement0 == null ? 1 : 0) == (eCFieldElement1 == null ? 1 : 0)) {
                this.withCompression = z;
                return;
            }
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }

        Fp(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
            super(eCCurve0, eCFieldElement0, eCFieldElement1, arr_eCFieldElement);
            this.withCompression = z;
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint add(ECPoint eCPoint0) {
        }

        protected ECFieldElement calculateJacobianModifiedW(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        protected ECPoint detach() {
            return new Fp(null, this.getAffineXCoord(), this.getAffineYCoord());
        }

        protected ECFieldElement doubleProductFromSquares(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        }

        protected ECFieldElement eight(ECFieldElement eCFieldElement0) {
        }

        protected ECFieldElement four(ECFieldElement eCFieldElement0) {
        }

        protected ECFieldElement getJacobianModifiedW() {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECFieldElement getZCoord(int v) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint negate() {
        }

        protected ECFieldElement three(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint threeTimes() {
            if(this.isInfinity()) {
                return this;
            }
            ECFieldElement eCFieldElement0 = this.y;
            if(eCFieldElement0.isZero()) {
                return this;
            }
            ECCurve eCCurve0 = this.getCurve();
            switch(eCCurve0.getCoordinateSystem()) {
                case 0: {
                    ECFieldElement eCFieldElement1 = this.x;
                    ECFieldElement eCFieldElement2 = this.two(eCFieldElement0);
                    ECFieldElement eCFieldElement3 = eCFieldElement2.square();
                    ECFieldElement eCFieldElement4 = this.three(eCFieldElement1.square()).add(this.getCurve().getA());
                    ECFieldElement eCFieldElement5 = eCFieldElement4.square();
                    ECFieldElement eCFieldElement6 = this.three(eCFieldElement1).multiply(eCFieldElement3).subtract(eCFieldElement5);
                    if(eCFieldElement6.isZero()) {
                        return this.getCurve().getInfinity();
                    }
                    ECFieldElement eCFieldElement7 = eCFieldElement6.multiply(eCFieldElement2).invert();
                    ECFieldElement eCFieldElement8 = eCFieldElement6.multiply(eCFieldElement7).multiply(eCFieldElement4);
                    ECFieldElement eCFieldElement9 = eCFieldElement3.square().multiply(eCFieldElement7).subtract(eCFieldElement8);
                    ECFieldElement eCFieldElement10 = eCFieldElement9.subtract(eCFieldElement8).multiply(eCFieldElement8.add(eCFieldElement9)).add(eCFieldElement1);
                    return new Fp(eCCurve0, eCFieldElement10, eCFieldElement1.subtract(eCFieldElement10).multiply(eCFieldElement9).subtract(eCFieldElement0), this.withCompression);
                }
                case 4: {
                    return this.twiceJacobianModified(false).add(this);
                }
                default: {
                    return this.twice().add(this);
                }
            }
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint timesPow2(int v) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint twice() {
        }

        protected Fp twiceJacobianModified(boolean z) {
        }

        @Override  // org.bouncycastle.math.ec.ECPoint
        public ECPoint twicePlus(ECPoint eCPoint0) {
        }

        protected ECFieldElement two(ECFieldElement eCFieldElement0) {
        }
    }

    protected static ECFieldElement[] EMPTY_ZS;
    protected ECCurve curve;
    protected Hashtable preCompTable;
    protected boolean withCompression;
    protected ECFieldElement x;
    protected ECFieldElement y;
    protected ECFieldElement[] zs;

    static {
    }

    protected ECPoint(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    protected ECPoint(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement) {
    }

    public abstract ECPoint add(ECPoint arg1);

    protected void checkNormalized() {
        if(this.isNormalized()) {
            return;
        }
        throw new IllegalStateException("point not in normal form");
    }

    protected ECPoint createScaledPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        boolean z = this.withCompression;
        return this.getCurve().createRawPoint(this.getRawXCoord().multiply(eCFieldElement0), this.getRawYCoord().multiply(eCFieldElement1), z);
    }

    protected abstract ECPoint detach();

    @Override
    public boolean equals(Object object0) {
    }

    public boolean equals(ECPoint eCPoint0) {
    }

    public ECFieldElement getAffineXCoord() {
    }

    public ECFieldElement getAffineYCoord() {
    }

    protected abstract boolean getCompressionYTilde();

    public ECCurve getCurve() {
        return this.curve;
    }

    protected int getCurveCoordinateSystem() {
        return this.curve == null ? 0 : this.curve.getCoordinateSystem();
    }

    public final ECPoint getDetachedPoint() {
    }

    public byte[] getEncoded() {
    }

    public byte[] getEncoded(boolean z) {
        if(this.isInfinity()) {
            return new byte[1];
        }
        ECPoint eCPoint0 = this.normalize();
        byte[] arr_b = eCPoint0.getXCoord().getEncoded();
        if(z) {
            byte[] arr_b1 = new byte[arr_b.length + 1];
            arr_b1[0] = (byte)(eCPoint0.getCompressionYTilde() ? 3 : 2);
            System.arraycopy(arr_b, 0, arr_b1, 1, arr_b.length);
            return arr_b1;
        }
        byte[] arr_b2 = eCPoint0.getYCoord().getEncoded();
        byte[] arr_b3 = new byte[arr_b.length + arr_b2.length + 1];
        arr_b3[0] = 4;
        System.arraycopy(arr_b, 0, arr_b3, 1, arr_b.length);
        System.arraycopy(arr_b2, 0, arr_b3, arr_b.length + 1, arr_b2.length);
        return arr_b3;
    }

    protected static ECFieldElement[] getInitialZCoords(ECCurve eCCurve0) {
    }

    public final ECFieldElement getRawXCoord() {
    }

    public final ECFieldElement getRawYCoord() {
    }

    protected final ECFieldElement[] getRawZCoords() {
    }

    public ECFieldElement getX() {
    }

    public ECFieldElement getXCoord() {
    }

    public ECFieldElement getY() {
    }

    public ECFieldElement getYCoord() {
    }

    public ECFieldElement getZCoord(int v) {
    }

    public ECFieldElement[] getZCoords() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isCompressed() {
    }

    public boolean isInfinity() {
    }

    public boolean isNormalized() {
    }

    public boolean isValid() {
    }

    public ECPoint multiply(BigInteger bigInteger0) {
    }

    public abstract ECPoint negate();

    public ECPoint normalize() {
    }

    ECPoint normalize(ECFieldElement eCFieldElement0) {
    }

    protected boolean satisfiesCofactor() {
    }

    protected abstract boolean satisfiesCurveEquation();

    public ECPoint scaleX(ECFieldElement eCFieldElement0) {
        return this.isInfinity() ? this : this.getCurve().createRawPoint(this.getRawXCoord().multiply(eCFieldElement0), this.getRawYCoord(), this.getRawZCoords(), this.withCompression);
    }

    public ECPoint scaleY(ECFieldElement eCFieldElement0) {
    }

    public abstract ECPoint subtract(ECPoint arg1);

    public ECPoint threeTimes() {
    }

    public ECPoint timesPow2(int v) {
        if(v >= 0) {
            ECPoint eCPoint0;
            for(eCPoint0 = this; true; eCPoint0 = eCPoint0.twice()) {
                --v;
                if(v < 0) {
                    return eCPoint0;
                }
            }
            return eCPoint0;
        }
        throw new IllegalArgumentException("\'e\' cannot be negative");
    }

    @Override
    public String toString() {
        if(this.isInfinity()) {
            return "INF";
        }
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append('(');
        stringBuffer0.append(this.getRawXCoord());
        stringBuffer0.append(',');
        stringBuffer0.append(this.getRawYCoord());
        for(int v = 0; v < this.zs.length; ++v) {
            stringBuffer0.append(',');
            stringBuffer0.append(this.zs[v]);
        }
        stringBuffer0.append(')');
        return stringBuffer0.toString();
    }

    public abstract ECPoint twice();

    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

