package dji.thirdparty.sanselan.common;

public abstract class RationalNumberUtilities extends Number {
    static class Option {
        public final double error;
        public final RationalNumber rationalNumber;

        private Option(RationalNumber rationalNumber0, double f) {
        }

        public static final Option factory(RationalNumber rationalNumber0, double f) {
        }

        @Override
        public String toString() {
        }
    }

    private static final double TOLERANCE;

    public static final RationalNumber getRationalNumber(double f) {
        RationalNumber rationalNumber2;
        RationalNumber rationalNumber1;
        RationalNumber rationalNumber0;
        int v1;
        if((f >= 2147483647.0)) {
            return new RationalNumber(0x7FFFFFFF, 1);
        }
        if((f <= -2147483647.0)) {
            return new RationalNumber(0x80000001, 1);
        }
        if((f < 0.0)) {
            f = Math.abs(f);
            v1 = 1;
        }
        else {
            v1 = 0;
        }
        if(f == 0.0) {
            return new RationalNumber(0, 1);
        }
        if((f >= 1.0)) {
            if((((double)(((int)f))) < f)) {
                rationalNumber0 = new RationalNumber(((int)f), 1);
                rationalNumber1 = new RationalNumber(((int)f) + 1, 1);
            }
            else {
                rationalNumber0 = new RationalNumber(((int)f) - 1, 1);
                rationalNumber1 = new RationalNumber(((int)f), 1);
            }
            rationalNumber2 = rationalNumber1;
        }
        else if((1.0 / ((double)(((int)(1.0 / f)))) < f)) {
            rationalNumber0 = new RationalNumber(1, ((int)(1.0 / f)));
            rationalNumber2 = new RationalNumber(1, ((int)(1.0 / f)) - 1);
        }
        else {
            rationalNumber0 = new RationalNumber(1, ((int)(1.0 / f)) + 1);
            rationalNumber2 = new RationalNumber(1, ((int)(1.0 / f)));
        }
        Option rationalNumberUtilities$Option0 = Option.factory(rationalNumber0, f);
        Option rationalNumberUtilities$Option1 = Option.factory(rationalNumber2, f);
        Option rationalNumberUtilities$Option2 = rationalNumberUtilities$Option0.error < rationalNumberUtilities$Option1.error ? rationalNumberUtilities$Option0 : rationalNumberUtilities$Option1;
        for(int v = 0; ((rationalNumberUtilities$Option2.error > 1.000000E-08)) && v < 100; ++v) {
            RationalNumber rationalNumber3 = RationalNumber.factoryMethod(((long)rationalNumberUtilities$Option0.rationalNumber.numerator) + ((long)rationalNumberUtilities$Option1.rationalNumber.numerator), ((long)rationalNumberUtilities$Option0.rationalNumber.divisor) + ((long)rationalNumberUtilities$Option1.rationalNumber.divisor));
            Option rationalNumberUtilities$Option3 = Option.factory(rationalNumber3, f);
            if((f < rationalNumber3.doubleValue())) {
                if(rationalNumberUtilities$Option1.error <= rationalNumberUtilities$Option3.error) {
                    break;
                }
                rationalNumberUtilities$Option1 = rationalNumberUtilities$Option3;
            }
            else {
                if(rationalNumberUtilities$Option0.error <= rationalNumberUtilities$Option3.error) {
                    break;
                }
                rationalNumberUtilities$Option0 = rationalNumberUtilities$Option3;
            }
            if((rationalNumberUtilities$Option3.error < rationalNumberUtilities$Option2.error)) {
                rationalNumberUtilities$Option2 = rationalNumberUtilities$Option3;
            }
        }
        return v1 == 0 ? rationalNumberUtilities$Option2.rationalNumber : rationalNumberUtilities$Option2.rationalNumber.negate();
    }
}

