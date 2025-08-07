package org.bouncycastle.math;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Arrays;

public abstract class Primes {
    public static class MROutput {
        private BigInteger factor;
        private boolean provablyComposite;

        private MROutput(boolean z, BigInteger bigInteger0) {
        }

        static MROutput access$000() {
        }

        static MROutput access$100(BigInteger bigInteger0) {
        }

        static MROutput access$200() {
            return MROutput.provablyCompositeNotPrimePower();
        }

        public BigInteger getFactor() {
        }

        public boolean isNotPrimePower() {
        }

        public boolean isProvablyComposite() {
        }

        private static MROutput probablyPrime() {
            return new MROutput(false, null);
        }

        private static MROutput provablyCompositeNotPrimePower() {
        }

        private static MROutput provablyCompositeWithFactor(BigInteger bigInteger0) {
        }
    }

    public static class STOutput {
        private BigInteger prime;
        private int primeGenCounter;
        private byte[] primeSeed;

        private STOutput(BigInteger bigInteger0, byte[] arr_b, int v) {
        }

        STOutput(BigInteger bigInteger0, byte[] arr_b, int v, org.bouncycastle.math.Primes.1 primes$10) {
        }

        public BigInteger getPrime() {
        }

        public int getPrimeGenCounter() {
        }

        public byte[] getPrimeSeed() {
        }
    }

    private static final BigInteger ONE;
    public static final int SMALL_FACTOR_LIMIT;
    private static final BigInteger THREE;
    private static final BigInteger TWO;

    static {
        Primes.ONE = BigInteger.valueOf(1L);
        Primes.TWO = BigInteger.valueOf(2L);
        Primes.THREE = BigInteger.valueOf(3L);
    }

    private static void checkCandidate(BigInteger bigInteger0, String s) {
    }

    public static MROutput enhancedMRProbablePrimeTest(BigInteger bigInteger0, SecureRandom secureRandom0, int v) {
    }

    private static int extract32(byte[] arr_b) {
    }

    public static STOutput generateSTRandomPrime(Digest digest0, int v, byte[] arr_b) {
        if(digest0 != null) {
            if(v >= 2) {
                if(arr_b != null && arr_b.length != 0) {
                    return Primes.implSTRandomPrime(digest0, v, Arrays.clone(arr_b));
                }
                throw new IllegalArgumentException("\'inputSeed\' cannot be null or empty");
            }
            throw new IllegalArgumentException("\'length\' must be >= 2");
        }
        throw new IllegalArgumentException("\'hash\' cannot be null");
    }

    public static boolean hasAnySmallFactors(BigInteger bigInteger0) {
    }

    private static void hash(Digest digest0, byte[] arr_b, byte[] arr_b1, int v) {
    }

    private static BigInteger hashGen(Digest digest0, byte[] arr_b, int v) {
    }

    private static boolean implHasAnySmallFactors(BigInteger bigInteger0) {
    }

    private static boolean implMRProbablePrimeToBase(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, int v, BigInteger bigInteger3) {
    }

    private static STOutput implSTRandomPrime(Digest digest0, int v, byte[] arr_b) {
    }

    private static void inc(byte[] arr_b, int v) {
        int v1 = arr_b.length;
        while(v > 0) {
            --v1;
            if(v1 < 0) {
                return;
            }
            int v2 = v + (arr_b[v1] & 0xFF);
            arr_b[v1] = (byte)v2;
            v = v2 >>> 8;
        }
    }

    public static boolean isMRProbablePrime(BigInteger bigInteger0, SecureRandom secureRandom0, int v) {
    }

    public static boolean isMRProbablePrimeToBase(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private static boolean isPrime32(long v) {
    }

    class org.bouncycastle.math.Primes.1 {
    }

}

