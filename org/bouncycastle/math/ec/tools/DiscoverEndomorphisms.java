package org.bouncycastle.math.ec.tools;

import java.math.BigInteger;
import org.bouncycastle.asn1.x9.ECNamedCurveTable;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;

public class DiscoverEndomorphisms {
    private static final int radix;

    private static boolean areRelativelyPrime(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private static BigInteger[] calculateRange(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    private static BigInteger[] chooseShortest(BigInteger[] arr_bigInteger, BigInteger[] arr_bigInteger1) {
    }

    private static void discoverEndomorphisms(String s) {
        X9ECParameters x9ECParameters0 = ECNamedCurveTable.getByName(s);
        if(x9ECParameters0 == null) {
            System.err.println("Unknown curve: " + s);
            return;
        }
        ECCurve eCCurve0 = x9ECParameters0.getCurve();
        if((ECAlgorithms.isFpCurve(eCCurve0)) && ((eCCurve0.getA().isZero()) && (eCCurve0.getField().getCharacteristic().mod(ECConstants.THREE).equals(ECConstants.ONE)))) {
            System.out.println("Curve \'" + s + "\' has a \'GLV Type B\' endomorphism with these parameters:");
            DiscoverEndomorphisms.printGLVTypeBParameters(x9ECParameters0);
        }
    }

    public static void discoverEndomorphisms(X9ECParameters x9ECParameters0) {
        if(x9ECParameters0 != null) {
            ECCurve eCCurve0 = x9ECParameters0.getCurve();
            if((ECAlgorithms.isFpCurve(eCCurve0)) && ((eCCurve0.getA().isZero()) && (eCCurve0.getField().getCharacteristic().mod(ECConstants.THREE).equals(ECConstants.ONE)))) {
                System.out.println("Curve has a \'GLV Type B\' endomorphism with these parameters:");
                DiscoverEndomorphisms.printGLVTypeBParameters(x9ECParameters0);
            }
            return;
        }
        throw new NullPointerException("x9");
    }

    private static BigInteger[] extEuclidBezout(BigInteger[] arr_bigInteger) {
        int v = arr_bigInteger[0].compareTo(arr_bigInteger[1]) >= 0 ? 0 : 1;
        if(v != 0) {
            DiscoverEndomorphisms.swap(arr_bigInteger);
        }
        BigInteger bigInteger0 = arr_bigInteger[0];
        BigInteger bigInteger1 = ECConstants.ONE;
        BigInteger bigInteger2 = ECConstants.ZERO;
        BigInteger bigInteger3 = ECConstants.ZERO;
        BigInteger bigInteger4 = ECConstants.ONE;
        BigInteger bigInteger5 = arr_bigInteger[1];
        BigInteger bigInteger6 = bigInteger0;
        while(bigInteger5.compareTo(ECConstants.ONE) > 0) {
            BigInteger[] arr_bigInteger1 = bigInteger6.divideAndRemainder(bigInteger5);
            BigInteger bigInteger7 = arr_bigInteger1[0];
            BigInteger bigInteger8 = bigInteger5;
            bigInteger5 = arr_bigInteger1[1];
            bigInteger6 = bigInteger8;
            BigInteger bigInteger9 = bigInteger2;
            bigInteger2 = bigInteger1.subtract(bigInteger7.multiply(bigInteger2));
            bigInteger1 = bigInteger9;
            BigInteger bigInteger10 = bigInteger4;
            bigInteger4 = bigInteger3.subtract(bigInteger7.multiply(bigInteger4));
            bigInteger3 = bigInteger10;
        }
        if(bigInteger5.signum() <= 0) {
            return null;
        }
        BigInteger[] arr_bigInteger2 = {bigInteger2, bigInteger4};
        if(v != 0) {
            DiscoverEndomorphisms.swap(arr_bigInteger2);
        }
        return arr_bigInteger2;
    }

    private static BigInteger[] extEuclidGLV(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private static ECFieldElement[] findBetaValues(ECCurve eCCurve0) {
    }

    private static BigInteger[] intersect(BigInteger[] arr_bigInteger, BigInteger[] arr_bigInteger1) {
    }

    private static boolean isLessThanSqrt(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private static boolean isShorter(BigInteger[] arr_bigInteger, BigInteger[] arr_bigInteger1) {
    }

    private static boolean isVectorBoundedBySqrt(BigInteger[] arr_bigInteger, BigInteger bigInteger0) {
    }

    private static BigInteger isqrt(BigInteger bigInteger0) {
    }

    public static void main(String[] arr_s) {
    }

    private static BigInteger[] order(BigInteger bigInteger0, BigInteger bigInteger1) {
        return bigInteger0.compareTo(bigInteger1) > 0 ? new BigInteger[]{bigInteger1, bigInteger0} : new BigInteger[]{bigInteger0, bigInteger1};
    }

    private static void printGLVTypeBParameters(X9ECParameters x9ECParameters0) {
    }

    private static void printGLVTypeBParameters(X9ECParameters x9ECParameters0, BigInteger bigInteger0, ECFieldElement[] arr_eCFieldElement) {
    }

    private static void printProperty(String s, Object object0) {
    }

    private static BigInteger roundQuotient(BigInteger bigInteger0, BigInteger bigInteger1) {
        int v = bigInteger0.signum() == bigInteger1.signum() ? 0 : 1;
        BigInteger bigInteger2 = bigInteger0.abs();
        BigInteger bigInteger3 = bigInteger1.abs();
        BigInteger bigInteger4 = bigInteger2.add(bigInteger3.shiftRight(1)).divide(bigInteger3);
        return v == 0 ? bigInteger4 : bigInteger4.negate();
    }

    private static BigInteger[] solveQuadraticEquation(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    private static void swap(BigInteger[] arr_bigInteger) {
    }
}

