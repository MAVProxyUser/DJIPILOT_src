package dji.thirdparty.sanselan.common;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class RationalNumber extends Number {
    public final int divisor;
    public final int numerator;
    private static final long serialVersionUID;

    public RationalNumber(int v, int v1) {
    }

    @Override
    public double doubleValue() {
    }

    public static final RationalNumber factoryMethod(long v, long v1) {
    }

    @Override
    public float floatValue() {
    }

    private static long gcd(long v, long v1) {
    }

    @Override
    public int intValue() {
    }

    public boolean isValid() {
    }

    @Override
    public long longValue() {
    }

    public RationalNumber negate() {
    }

    public String toDisplayString() {
        if(this.numerator % this.divisor == 0) {
            return "" + this.numerator / this.divisor;
        }
        NumberFormat numberFormat0 = DecimalFormat.getInstance();
        numberFormat0.setMaximumFractionDigits(3);
        return numberFormat0.format(((double)this.numerator) / ((double)this.divisor));
    }

    @Override
    public String toString() {
    }
}

