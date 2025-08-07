package org.bouncycastle.math.ec;

import java.math.BigInteger;

class SimpleBigDecimal {
    private final BigInteger bigInt;
    private final int scale;
    private static final long serialVersionUID;

    public SimpleBigDecimal(BigInteger bigInteger0, int v) {
        if(v >= 0) {
            this.bigInt = bigInteger0;
            this.scale = v;
            return;
        }
        throw new IllegalArgumentException("scale may not be negative");
    }

    public SimpleBigDecimal add(BigInteger bigInteger0) {
    }

    public SimpleBigDecimal add(SimpleBigDecimal simpleBigDecimal0) {
    }

    public SimpleBigDecimal adjustScale(int v) {
    }

    private void checkScale(SimpleBigDecimal simpleBigDecimal0) {
    }

    public int compareTo(BigInteger bigInteger0) {
        BigInteger bigInteger1 = bigInteger0.shiftLeft(this.scale);
        return this.bigInt.compareTo(bigInteger1);
    }

    public int compareTo(SimpleBigDecimal simpleBigDecimal0) {
    }

    public SimpleBigDecimal divide(BigInteger bigInteger0) {
    }

    public SimpleBigDecimal divide(SimpleBigDecimal simpleBigDecimal0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public BigInteger floor() {
    }

    public static SimpleBigDecimal getInstance(BigInteger bigInteger0, int v) {
    }

    public int getScale() {
    }

    @Override
    public int hashCode() {
    }

    public int intValue() {
    }

    public long longValue() {
    }

    public SimpleBigDecimal multiply(BigInteger bigInteger0) {
    }

    public SimpleBigDecimal multiply(SimpleBigDecimal simpleBigDecimal0) {
        this.checkScale(simpleBigDecimal0);
        return new SimpleBigDecimal(this.bigInt.multiply(simpleBigDecimal0.bigInt), this.scale + this.scale);
    }

    public SimpleBigDecimal negate() {
    }

    public BigInteger round() {
    }

    public SimpleBigDecimal shiftLeft(int v) {
    }

    public SimpleBigDecimal subtract(BigInteger bigInteger0) {
    }

    public SimpleBigDecimal subtract(SimpleBigDecimal simpleBigDecimal0) {
    }

    @Override
    public String toString() {
    }
}

