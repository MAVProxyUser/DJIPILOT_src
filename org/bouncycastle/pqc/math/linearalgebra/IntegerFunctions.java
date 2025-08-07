package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;
import java.security.SecureRandom;

public final class IntegerFunctions {
    private static final BigInteger FOUR;
    private static final BigInteger ONE;
    private static final int[] SMALL_PRIMES;
    private static final long SMALL_PRIME_PRODUCT;
    private static final BigInteger TWO;
    private static final BigInteger ZERO;
    private static final int[] jacobiTable;
    private static SecureRandom sr;

    static {
    }

    public static BigInteger binomial(int v, int v1) {
    }

    public static int bitCount(int v) {
    }

    public static int ceilLog(int v) {
        int v1 = 1;
        int v2;
        for(v2 = 0; v1 < v; ++v2) {
            v1 <<= 1;
        }
        return v2;
    }

    public static int ceilLog(BigInteger bigInteger0) {
    }

    public static int ceilLog256(int v) {
    }

    public static int ceilLog256(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 == 0) {
            return 1;
        }
        if(v1 < 0) {
            v = -v;
        }
        int v2 = 0;
        while(v > 0L) {
            ++v2;
            v >>>= 8;
        }
        return v2;
    }

    public static BigInteger divideAndRound(BigInteger bigInteger0, BigInteger bigInteger1) {
        if(bigInteger0.signum() < 0) {
            return IntegerFunctions.divideAndRound(bigInteger0.negate(), bigInteger1).negate();
        }
        return bigInteger1.signum() >= 0 ? bigInteger0.shiftLeft(1).add(bigInteger1).divide(bigInteger1.shiftLeft(1)) : IntegerFunctions.divideAndRound(bigInteger0, bigInteger1.negate()).negate();
    }

    public static BigInteger[] divideAndRound(BigInteger[] arr_bigInteger, BigInteger bigInteger0) {
    }

    public static int[] extGCD(int v, int v1) {
    }

    public static BigInteger[] extgcd(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public static float floatPow(float f, int v) {
    }

    public static int floorLog(int v) {
    }

    public static int floorLog(BigInteger bigInteger0) {
    }

    public static int gcd(int v, int v1) {
    }

    public static float intRoot(int v, int v1) {
    }

    public static byte[] integerToOctets(BigInteger bigInteger0) {
    }

    public static boolean isIncreasing(int[] arr_v) {
    }

    public static int isPower(int v, int v1) {
        if(v <= 0) {
            return -1;
        }
        int v2;
        for(v2 = 0; v > 1; ++v2) {
            if(v % v1 != 0) {
                return -1;
            }
            v /= v1;
        }
        return v2;
    }

    public static boolean isPrime(int v) {
    }

    public static int jacobi(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public static BigInteger leastCommonMultiple(BigInteger[] arr_bigInteger) {
        BigInteger bigInteger0 = arr_bigInteger[0];
        for(int v = 1; v < arr_bigInteger.length; ++v) {
            BigInteger bigInteger1 = bigInteger0.gcd(arr_bigInteger[v]);
            bigInteger0 = bigInteger0.multiply(arr_bigInteger[v]).divide(bigInteger1);
        }
        return bigInteger0;
    }

    public static int leastDiv(int v) {
    }

    public static double log(double f) {
        if(((f > 0.0)) && ((f < 1.0))) {
            return -IntegerFunctions.log(1.0 / f);
        }
        int v = 0;
        double f1 = 1.0;
        double f2 = f;
        while((f2 > 2.0)) {
            f2 /= 2.0;
            ++v;
            f1 *= 2.0;
        }
        return ((double)v) + IntegerFunctions.logBKM(f / f1);
    }

    public static double log(long v) {
    }

    private static double logBKM(double f) {
        double f1 = 1.0;
        double f2 = 0.0;
        double f3 = 1.0;
        for(int v = 0; v < 53; ++v) {
            double f4 = f1 * f3 + f1;
            if((f4 <= f)) {
                f2 += new double[]{1.0, 0.584963, 0.321928, 0.169925, 0.087463, 0.044394, 0.022368, 0.011227, 0.005625, 0.002815, 0.001408, 0.000704, 0.000352, 0.000176, 0.000088, 0.000044, 0.000022, 0.000011, 0.000006, 0.000003, 0.000001, 0.000001, 3.439653E-07, 1.719826E-07, 8.599132E-08, 4.299566E-08, 2.149783E-08, 1.074892E-08, 5.374458E-09, 2.687229E-09, 1.343614E-09, 6.718072E-10, 3.359036E-10, 1.679518E-10, 8.397590E-11, 4.198795E-11, 2.099398E-11, 1.049699E-11, 5.248494E-12, 2.624247E-12, 1.312123E-12, 6.560617E-13, 3.280309E-13, 1.640154E-13, 8.200772E-14, 4.100386E-14, 2.050193E-14, 1.025096E-14, 5.125482E-15, 2.562741E-15, 1.281371E-15, 6.406853E-16, 3.203427E-16, 1.601713E-16, 8.008566E-17, 4.004283E-17, 2.002142E-17, 1.001071E-17, 5.005354E-18, 2.502677E-18, 1.251338E-18, 6.256692E-19, 3.128346E-19, 1.564173E-19, 7.820865E-20, 3.910433E-20, 1.955216E-20, 9.776082E-21, 4.888041E-21, 2.444020E-21, 1.222010E-21, 6.110051E-22, 3.055026E-22, 1.527513E-22, 7.637564E-23, 3.818782E-23, 1.909391E-23, 9.546955E-24, 4.773477E-24, 2.386739E-24, 1.193369E-24, 5.966847E-25, 2.983423E-25, 1.491712E-25, 7.458559E-26, 3.729279E-26, 1.864640E-26, 9.323198E-27, 4.661599E-27, 2.330800E-27, 1.165400E-27, 5.826999E-28, 2.913499E-28, 1.456750E-28, 7.283749E-29, 3.641874E-29, 1.820937E-29, 9.104686E-30, 4.552343E-30, 2.276171E-30}[v];
                f1 = f4;
            }
            f3 *= 0.5;
        }
        return f2;
    }

    public static int maxPower(int v) {
    }

    public static long mod(long v, long v1) {
    }

    public static int modInverse(int v, int v1) {
    }

    public static long modInverse(long v, long v1) {
    }

    public static int modPow(int v, int v1, int v2) {
    }

    public static BigInteger nextPrime(long v) {
    }

    public static BigInteger nextProbablePrime(BigInteger bigInteger0) {
        return IntegerFunctions.nextProbablePrime(bigInteger0, 20);
    }

    public static BigInteger nextProbablePrime(BigInteger bigInteger0, int v) {
        BigInteger bigInteger2;
        if(bigInteger0.signum() >= 0 && bigInteger0.signum() != 0 && !bigInteger0.equals(IntegerFunctions.ONE)) {
            BigInteger bigInteger1 = bigInteger0.add(IntegerFunctions.ONE);
            if(bigInteger1.testBit(0)) {
            label_5:
                if(bigInteger1.bitLength() > 6) {
                    long v1 = bigInteger1.remainder(BigInteger.valueOf(0x8A5B6470AF95L)).longValue();
                    if(v1 % 3L == 0L || v1 % 5L == 0L || v1 % 7L == 0L || v1 % 11L == 0L || v1 % 13L == 0L || v1 % 17L == 0L || v1 % 19L == 0L || v1 % 23L == 0L || v1 % 29L == 0L || v1 % 0x1FL == 0L || v1 % 37L == 0L || v1 % 41L == 0L) {
                        bigInteger2 = IntegerFunctions.TWO;
                        bigInteger1 = bigInteger1.add(bigInteger2);
                        goto label_5;
                    }
                }
                if(bigInteger1.bitLength() < 4) {
                    return bigInteger1;
                }
                if(bigInteger1.isProbablePrime(v)) {
                    return bigInteger1;
                }
                bigInteger2 = IntegerFunctions.TWO;
            }
            else {
                bigInteger2 = IntegerFunctions.ONE;
            }
            bigInteger1 = bigInteger1.add(bigInteger2);
            goto label_5;
        }
        return IntegerFunctions.TWO;
    }

    public static int nextSmallerPrime(int v) {
    }

    public static BigInteger octetsToInteger(byte[] arr_b) {
    }

    public static BigInteger octetsToInteger(byte[] arr_b, int v, int v1) {
    }

    public static int order(int v, int v1) {
        int v2 = v % v1;
        if(v2 != 0) {
            int v3;
            for(v3 = 1; v2 != 1; ++v3) {
                v2 = v2 * v % v1;
                if(v2 < 0) {
                    v2 += v1;
                }
            }
            return v3;
        }
        throw new IllegalArgumentException(v + " is not an element of Z/(" + v1 + "Z)^*; it is not meaningful to compute its order.");
    }

    public static boolean passesSmallPrimeTest(BigInteger bigInteger0) {
    }

    public static int pow(int v, int v1) {
    }

    public static long pow(long v, int v1) {
        long v2 = 1L;
        while(v1 > 0) {
            if((v1 & 1) == 1) {
                v2 *= v;
            }
            v *= v;
            v1 >>>= 1;
        }
        return v2;
    }

    public static BigInteger randomize(BigInteger bigInteger0) {
    }

    public static BigInteger randomize(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    public static BigInteger reduceInto(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
        return bigInteger0.subtract(bigInteger1).mod(bigInteger2.subtract(bigInteger1)).add(bigInteger1);
    }

    public static BigInteger ressol(BigInteger bigInteger0, BigInteger bigInteger1) throws IllegalArgumentException {
        BigInteger bigInteger2 = bigInteger0.compareTo(IntegerFunctions.ZERO) >= 0 ? bigInteger0 : bigInteger0.add(bigInteger1);
        if(bigInteger2.equals(IntegerFunctions.ZERO)) {
            return IntegerFunctions.ZERO;
        }
        if(bigInteger1.equals(IntegerFunctions.TWO)) {
            return bigInteger2;
        }
        if((bigInteger1.testBit(0)) && (bigInteger1.testBit(1))) {
            if(IntegerFunctions.jacobi(bigInteger2, bigInteger1) == 1) {
                return bigInteger2.modPow(bigInteger1.add(IntegerFunctions.ONE).shiftRight(2), bigInteger1);
            }
            throw new IllegalArgumentException("No quadratic residue: " + bigInteger2 + ", " + bigInteger1);
        }
        BigInteger bigInteger3 = bigInteger1.subtract(IntegerFunctions.ONE);
        long v = 0L;
        while(!bigInteger3.testBit(0)) {
            ++v;
            bigInteger3 = bigInteger3.shiftRight(1);
        }
        BigInteger bigInteger4 = bigInteger3.subtract(IntegerFunctions.ONE).shiftRight(1);
        BigInteger bigInteger5 = bigInteger2.modPow(bigInteger4, bigInteger1);
        BigInteger bigInteger6 = bigInteger5.multiply(bigInteger5).remainder(bigInteger1).multiply(bigInteger2).remainder(bigInteger1);
        BigInteger bigInteger7 = bigInteger5.multiply(bigInteger2).remainder(bigInteger1);
        if(bigInteger6.equals(IntegerFunctions.ONE)) {
            return bigInteger7;
        }
        BigInteger bigInteger8;
        for(bigInteger8 = IntegerFunctions.TWO; IntegerFunctions.jacobi(bigInteger8, bigInteger1) == 1; bigInteger8 = bigInteger8.add(IntegerFunctions.ONE)) {
        }
        BigInteger bigInteger9 = bigInteger8.modPow(bigInteger4.multiply(IntegerFunctions.TWO).add(IntegerFunctions.ONE), bigInteger1);
        while(bigInteger6.compareTo(IntegerFunctions.ONE) == 1) {
            long v1 = 0L;
            BigInteger bigInteger10 = bigInteger6;
            while(!bigInteger10.equals(IntegerFunctions.ONE)) {
                bigInteger10 = bigInteger10.multiply(bigInteger10).mod(bigInteger1);
                ++v1;
            }
            long v2 = v - v1;
            if(v2 != 0L) {
                BigInteger bigInteger11 = IntegerFunctions.ONE;
                for(long v3 = 0L; v3 < v2 - 1L; ++v3) {
                    bigInteger11 = bigInteger11.shiftLeft(1);
                }
                BigInteger bigInteger12 = bigInteger9.modPow(bigInteger11, bigInteger1);
                bigInteger7 = bigInteger7.multiply(bigInteger12).remainder(bigInteger1);
                bigInteger9 = bigInteger12.multiply(bigInteger12).remainder(bigInteger1);
                bigInteger6 = bigInteger6.multiply(bigInteger9).mod(bigInteger1);
                v = v1;
                continue;
            }
            throw new IllegalArgumentException("No quadratic residue: " + bigInteger2 + ", " + bigInteger1);
        }
        return bigInteger7;
    }

    public static BigInteger squareRoot(BigInteger bigInteger0) {
    }
}

