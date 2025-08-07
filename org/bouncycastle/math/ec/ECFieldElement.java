package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.util.Arrays;

public abstract class ECFieldElement implements ECConstants {
    public static class F2m extends ECFieldElement {
        public static final int GNB;
        public static final int PPB;
        public static final int TPB;
        private int[] ks;
        private int m;
        private int representation;
        private LongArray x;

        public F2m(int v, int v1, int v2, int v3, BigInteger bigInteger0) {
            if(bigInteger0 != null && bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= v) {
                if(v2 == 0 && v3 == 0) {
                    this.representation = 2;
                    this.ks = new int[]{v1};
                    this.m = v;
                    this.x = new LongArray(bigInteger0);
                    return;
                }
                if(v2 < v3) {
                    if(v2 > 0) {
                        this.representation = 3;
                        this.ks = new int[]{v1, v2, v3};
                        this.m = v;
                        this.x = new LongArray(bigInteger0);
                        return;
                    }
                    throw new IllegalArgumentException("k2 must be larger than 0");
                }
                throw new IllegalArgumentException("k2 must be smaller than k3");
            }
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }

        public F2m(int v, int v1, BigInteger bigInteger0) {
        }

        private F2m(int v, int[] arr_v, LongArray longArray0) {
            this.m = v;
            this.representation = arr_v.length == 1 ? 2 : 3;
            this.ks = arr_v;
            this.x = longArray0;
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement0) {
            LongArray longArray0 = (LongArray)this.x.clone();
            longArray0.addShiftedByWords(((F2m)eCFieldElement0).x, 0);
            return new F2m(this.m, this.ks, longArray0);
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement addOne() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public int bitLength() {
        }

        public static void checkFieldElements(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public String getFieldName() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public int getFieldSize() {
        }

        public int getK1() {
        }

        public int getK2() {
            return this.ks.length < 2 ? 0 : this.ks[1];
        }

        public int getK3() {
        }

        public int getM() {
        }

        public int getRepresentation() {
        }

        @Override
        public int hashCode() {
            int v = Arrays.hashCode(this.ks);
            return this.x.hashCode() ^ this.m ^ v;
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement invert() {
            return new F2m(this.m, this.ks, this.x.modInverse(this.m, this.ks));
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public boolean isOne() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public boolean isZero() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement negate() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement sqrt() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement square() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
            LongArray longArray0 = this.x;
            LongArray longArray1 = ((F2m)eCFieldElement0).x;
            LongArray longArray2 = ((F2m)eCFieldElement1).x;
            LongArray longArray3 = longArray0.square(this.m, this.ks);
            LongArray longArray4 = longArray1.multiply(longArray2, this.m, this.ks);
            if(longArray3 == longArray0) {
                longArray3 = (LongArray)longArray3.clone();
            }
            longArray3.addShiftedByWords(longArray4, 0);
            longArray3.reduce(this.m, this.ks);
            return new F2m(this.m, this.ks, longArray3);
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement squarePow(int v) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
            return this.add(eCFieldElement0);
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public boolean testBitZero() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public BigInteger toBigInteger() {
        }
    }

    public static class Fp extends ECFieldElement {
        BigInteger q;
        BigInteger r;
        BigInteger x;

        public Fp(BigInteger bigInteger0, BigInteger bigInteger1) {
        }

        Fp(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement addOne() {
        }

        static BigInteger calculateResidue(BigInteger bigInteger0) {
        }

        private ECFieldElement checkSqrt(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public String getFieldName() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public int getFieldSize() {
        }

        public BigInteger getQ() {
        }

        @Override
        public int hashCode() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement invert() {
        }

        private BigInteger[] lucasSequence(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
        }

        protected BigInteger modAdd(BigInteger bigInteger0, BigInteger bigInteger1) {
        }

        protected BigInteger modDouble(BigInteger bigInteger0) {
        }

        protected BigInteger modHalf(BigInteger bigInteger0) {
        }

        protected BigInteger modHalfAbs(BigInteger bigInteger0) {
        }

        protected BigInteger modInverse(BigInteger bigInteger0) {
        }

        protected BigInteger modMult(BigInteger bigInteger0, BigInteger bigInteger1) {
        }

        protected BigInteger modReduce(BigInteger bigInteger0) {
        }

        protected BigInteger modSubtract(BigInteger bigInteger0, BigInteger bigInteger1) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement negate() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement sqrt() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement square() {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
            BigInteger bigInteger0 = this.x;
            BigInteger bigInteger1 = eCFieldElement0.toBigInteger();
            BigInteger bigInteger2 = eCFieldElement1.toBigInteger();
            BigInteger bigInteger3 = bigInteger0.multiply(bigInteger0);
            BigInteger bigInteger4 = bigInteger1.multiply(bigInteger2);
            return new Fp(this.q, this.r, this.modReduce(bigInteger3.add(bigInteger4)));
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
        }

        @Override  // org.bouncycastle.math.ec.ECFieldElement
        public BigInteger toBigInteger() {
        }
    }

    public abstract ECFieldElement add(ECFieldElement arg1);

    public abstract ECFieldElement addOne();

    public int bitLength() {
    }

    public abstract ECFieldElement divide(ECFieldElement arg1);

    public byte[] getEncoded() {
    }

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract ECFieldElement invert();

    public boolean isOne() {
        return this.bitLength() == 1;
    }

    public boolean isZero() {
    }

    public abstract ECFieldElement multiply(ECFieldElement arg1);

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        return this.multiply(eCFieldElement0).add(eCFieldElement1.multiply(eCFieldElement2));
    }

    public abstract ECFieldElement negate();

    public abstract ECFieldElement sqrt();

    public abstract ECFieldElement square();

    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        return this.square().subtract(eCFieldElement0.multiply(eCFieldElement1));
    }

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public ECFieldElement squarePow(int v) {
    }

    public abstract ECFieldElement subtract(ECFieldElement arg1);

    public boolean testBitZero() {
    }

    public abstract BigInteger toBigInteger();

    @Override
    public String toString() {
    }
}

