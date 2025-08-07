package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.endo.ECEndomorphism;
import org.bouncycastle.math.field.FiniteField;

public abstract class ECCurve {
    public static abstract class AbstractF2m extends ECCurve {
        private BigInteger[] si;

        protected AbstractF2m(int v, int v1, int v2, int v3) {
        }

        private static FiniteField buildField(int v, int v1, int v2, int v3) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public ECPoint createPoint(BigInteger bigInteger0, BigInteger bigInteger1, boolean z) {
            ECFieldElement eCFieldElement0 = this.fromBigInteger(bigInteger0);
            ECFieldElement eCFieldElement1 = this.fromBigInteger(bigInteger1);
            switch(this.getCoordinateSystem()) {
                case 5: 
                case 6: {
                    break;
                }
                default: {
                    return this.createRawPoint(eCFieldElement0, eCFieldElement1, z);
                }
            }
            if(!eCFieldElement0.isZero()) {
                eCFieldElement1 = eCFieldElement1.divide(eCFieldElement0).add(eCFieldElement0);
            }
            else if(!eCFieldElement1.square().equals(this.getB())) {
                throw new IllegalArgumentException();
            }
            return this.createRawPoint(eCFieldElement0, eCFieldElement1, z);
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECPoint decompressPoint(int v, BigInteger bigInteger0) {
            ECFieldElement eCFieldElement1;
            ECFieldElement eCFieldElement0 = this.fromBigInteger(bigInteger0);
            if(eCFieldElement0.isZero()) {
                eCFieldElement1 = this.getB().sqrt();
            }
            else {
                ECFieldElement eCFieldElement2 = this.solveQuadraticEquation(eCFieldElement0.square().invert().multiply(this.getB()).add(this.getA()).add(eCFieldElement0));
                if(eCFieldElement2 == null) {
                    eCFieldElement1 = null;
                }
                else {
                    if(eCFieldElement2.testBitZero() != (v == 1)) {
                        eCFieldElement2 = eCFieldElement2.addOne();
                    }
                    switch(this.getCoordinateSystem()) {
                        case 5: 
                        case 6: {
                            eCFieldElement1 = eCFieldElement2.add(eCFieldElement0);
                            break;
                        }
                        default: {
                            eCFieldElement1 = eCFieldElement2.multiply(eCFieldElement0);
                        }
                    }
                }
            }
            if(eCFieldElement1 != null) {
                return this.createRawPoint(eCFieldElement0, eCFieldElement1, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        BigInteger[] getSi() {
        }

        public static BigInteger inverse(int v, int[] arr_v, BigInteger bigInteger0) {
        }

        public boolean isKoblitz() {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public boolean isValidFieldElement(BigInteger bigInteger0) {
        }

        private ECFieldElement solveQuadraticEquation(ECFieldElement eCFieldElement0) {
        }
    }

    public static abstract class AbstractFp extends ECCurve {
        protected AbstractFp(BigInteger bigInteger0) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECPoint decompressPoint(int v, BigInteger bigInteger0) {
            ECFieldElement eCFieldElement0 = this.fromBigInteger(bigInteger0);
            ECFieldElement eCFieldElement1 = eCFieldElement0.square().add(this.a).multiply(eCFieldElement0).add(this.b).sqrt();
            if(eCFieldElement1 != null) {
                if(eCFieldElement1.testBitZero() != (v == 1)) {
                    eCFieldElement1 = eCFieldElement1.negate();
                }
                return this.createRawPoint(eCFieldElement0, eCFieldElement1, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public boolean isValidFieldElement(BigInteger bigInteger0) {
        }
    }

    public class Config {
        protected int coord;
        protected ECEndomorphism endomorphism;
        protected ECMultiplier multiplier;

        Config(ECCurve eCCurve0, int v, ECEndomorphism eCEndomorphism0, ECMultiplier eCMultiplier0) {
        }

        public ECCurve create() {
        }

        public Config setCoordinateSystem(int v) {
        }

        public Config setEndomorphism(ECEndomorphism eCEndomorphism0) {
        }

        public Config setMultiplier(ECMultiplier eCMultiplier0) {
        }
    }

    public static class F2m extends AbstractF2m {
        private static final int F2M_DEFAULT_COORDS;
        private org.bouncycastle.math.ec.ECPoint.F2m infinity;
        private int k1;
        private int k2;
        private int k3;
        private int m;

        public F2m(int v, int v1, int v2, int v3, BigInteger bigInteger0, BigInteger bigInteger1) {
        }

        public F2m(int v, int v1, int v2, int v3, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
        }

        protected F2m(int v, int v1, int v2, int v3, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, BigInteger bigInteger0, BigInteger bigInteger1) {
            super(v, v1, v2, v3);
            this.m = v;
            this.k1 = v1;
            this.k2 = v2;
            this.k3 = v3;
            this.order = bigInteger0;
            this.cofactor = bigInteger1;
            this.infinity = new org.bouncycastle.math.ec.ECPoint.F2m(this, null, null);
            this.a = eCFieldElement0;
            this.b = eCFieldElement1;
            this.coord = 6;
        }

        public F2m(int v, int v1, BigInteger bigInteger0, BigInteger bigInteger1) {
            this(v, v1, 0, 0, bigInteger0, bigInteger1, null, null);
        }

        public F2m(int v, int v1, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(v, v1, 0, 0, bigInteger0, bigInteger1, bigInteger2, bigInteger3);
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECCurve cloneCurve() {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECMultiplier createDefaultMultiplier() {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public ECFieldElement fromBigInteger(BigInteger bigInteger0) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public int getFieldSize() {
        }

        public BigInteger getH() {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public ECPoint getInfinity() {
        }

        public int getK1() {
        }

        public int getK2() {
            return this.k2;
        }

        public int getK3() {
        }

        public int getM() {
        }

        public BigInteger getN() {
        }

        public boolean isTrinomial() {
            return this.k2 == 0 && this.k3 == 0;
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public boolean supportsCoordinateSystem(int v) {
        }
    }

    public static class Fp extends AbstractFp {
        private static final int FP_DEFAULT_COORDS;
        org.bouncycastle.math.ec.ECPoint.Fp infinity;
        BigInteger q;
        BigInteger r;

        public Fp(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
        }

        public Fp(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        }

        protected Fp(BigInteger bigInteger0, BigInteger bigInteger1, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        protected Fp(BigInteger bigInteger0, BigInteger bigInteger1, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, BigInteger bigInteger2, BigInteger bigInteger3) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECCurve cloneCurve() {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        protected ECPoint createRawPoint(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
            return new org.bouncycastle.math.ec.ECPoint.Fp(this, eCFieldElement0, eCFieldElement1, arr_eCFieldElement, z);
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

        public BigInteger getQ() {
            return this.q;
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public ECPoint importPoint(ECPoint eCPoint0) {
        }

        @Override  // org.bouncycastle.math.ec.ECCurve
        public boolean supportsCoordinateSystem(int v) {
        }
    }

    public static final int COORD_AFFINE;
    public static final int COORD_HOMOGENEOUS;
    public static final int COORD_JACOBIAN;
    public static final int COORD_JACOBIAN_CHUDNOVSKY;
    public static final int COORD_JACOBIAN_MODIFIED;
    public static final int COORD_LAMBDA_AFFINE;
    public static final int COORD_LAMBDA_PROJECTIVE;
    public static final int COORD_SKEWED;
    protected ECFieldElement a;
    protected ECFieldElement b;
    protected BigInteger cofactor;
    protected int coord;
    protected ECEndomorphism endomorphism;
    protected FiniteField field;
    protected ECMultiplier multiplier;
    protected BigInteger order;

    protected ECCurve(FiniteField finiteField0) {
    }

    protected void checkPoint(ECPoint eCPoint0) {
    }

    protected void checkPoints(ECPoint[] arr_eCPoint) {
    }

    protected void checkPoints(ECPoint[] arr_eCPoint, int v, int v1) {
    }

    protected abstract ECCurve cloneCurve();

    public Config configure() {
        Config eCCurve$Config0;
        synchronized(this) {
            eCCurve$Config0 = new Config(this, this.coord, this.endomorphism, this.multiplier);
        }
        return eCCurve$Config0;
    }

    protected ECMultiplier createDefaultMultiplier() {
    }

    public ECPoint createPoint(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public ECPoint createPoint(BigInteger bigInteger0, BigInteger bigInteger1, boolean z) {
    }

    protected abstract ECPoint createRawPoint(ECFieldElement arg1, ECFieldElement arg2, boolean arg3);

    protected abstract ECPoint createRawPoint(ECFieldElement arg1, ECFieldElement arg2, ECFieldElement[] arg3, boolean arg4);

    public ECPoint decodePoint(byte[] arr_b) {
    }

    protected abstract ECPoint decompressPoint(int arg1, BigInteger arg2);

    @Override
    public boolean equals(Object object0) {
    }

    public boolean equals(ECCurve eCCurve0) {
    }

    public abstract ECFieldElement fromBigInteger(BigInteger arg1);

    public ECFieldElement getA() {
    }

    public static int[] getAllCoordinateSystems() {
    }

    public ECFieldElement getB() {
    }

    public BigInteger getCofactor() {
    }

    public int getCoordinateSystem() {
    }

    public ECEndomorphism getEndomorphism() {
    }

    public FiniteField getField() {
    }

    public abstract int getFieldSize();

    public abstract ECPoint getInfinity();

    public ECMultiplier getMultiplier() {
    }

    public BigInteger getOrder() {
    }

    public PreCompInfo getPreCompInfo(ECPoint eCPoint0, String s) {
        this.checkPoint(eCPoint0);
        synchronized(eCPoint0) {
            PreCompInfo preCompInfo0 = eCPoint0.preCompTable == null ? null : ((PreCompInfo)eCPoint0.preCompTable.get(s));
            return preCompInfo0;
        }
    }

    @Override
    public int hashCode() {
    }

    public ECPoint importPoint(ECPoint eCPoint0) {
    }

    public abstract boolean isValidFieldElement(BigInteger arg1);

    public void normalizeAll(ECPoint[] arr_eCPoint) {
    }

    public void normalizeAll(ECPoint[] arr_eCPoint, int v, int v1, ECFieldElement eCFieldElement0) {
        this.checkPoints(arr_eCPoint, v, v1);
        switch(this.getCoordinateSystem()) {
            case 0: 
            case 5: {
                break;
            }
            default: {
                ECFieldElement[] arr_eCFieldElement = new ECFieldElement[v1];
                int[] arr_v = new int[v1];
                int v4 = 0;
                for(int v3 = 0; v3 < v1; ++v3) {
                    int v5 = v + v3;
                    ECPoint eCPoint0 = arr_eCPoint[v5];
                    if(eCPoint0 != null && (eCFieldElement0 != null || !eCPoint0.isNormalized())) {
                        arr_eCFieldElement[v4] = eCPoint0.getZCoord(0);
                        arr_v[v4] = v5;
                        ++v4;
                    }
                }
                if(v4 == 0) {
                    return;
                }
                ECAlgorithms.montgomeryTrick(arr_eCFieldElement, 0, v4, eCFieldElement0);
                for(int v2 = 0; v2 < v4; ++v2) {
                    int v6 = arr_v[v2];
                    arr_eCPoint[v6] = arr_eCPoint[v6].normalize(arr_eCFieldElement[v2]);
                }
                return;
            }
        }
        if(eCFieldElement0 == null) {
            return;
        }
        throw new IllegalArgumentException("\'iso\' not valid for affine coordinates");
    }

    public void setPreCompInfo(ECPoint eCPoint0, String s, PreCompInfo preCompInfo0) {
    }

    public boolean supportsCoordinateSystem(int v) {
    }

    public ECPoint validatePoint(BigInteger bigInteger0, BigInteger bigInteger1) {
        ECPoint eCPoint0 = this.createPoint(bigInteger0, bigInteger1);
        if(eCPoint0.isValid()) {
            return eCPoint0;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public ECPoint validatePoint(BigInteger bigInteger0, BigInteger bigInteger1, boolean z) {
    }
}

