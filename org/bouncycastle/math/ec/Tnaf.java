package org.bouncycastle.math.ec;

import java.math.BigInteger;

class Tnaf {
    private static final BigInteger MINUS_ONE;
    private static final BigInteger MINUS_THREE;
    private static final BigInteger MINUS_TWO;
    public static final byte POW_2_WIDTH;
    public static final byte WIDTH;
    public static final ZTauElement[] alpha0;
    public static final byte[][] alpha0Tnaf;
    public static final ZTauElement[] alpha1;
    public static final byte[][] alpha1Tnaf;

    static {
    }

    public static SimpleBigDecimal approximateDivisionByN(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, byte b, int v, int v1) {
    }

    public static BigInteger[] getLucas(byte b, int v, boolean z) {
    }

    public static byte getMu(int v) {
    }

    public static byte getMu(AbstractF2m eCCurve$AbstractF2m0) {
        if(eCCurve$AbstractF2m0.isKoblitz()) {
            return eCCurve$AbstractF2m0.getA().isZero() ? -1 : 1;
        }
        throw new IllegalArgumentException("No Koblitz curve (ABC), TNAF multiplication not possible");
    }

    public static byte getMu(ECFieldElement eCFieldElement0) {
    }

    public static org.bouncycastle.math.ec.ECPoint.AbstractF2m[] getPreComp(org.bouncycastle.math.ec.ECPoint.AbstractF2m eCPoint$AbstractF2m0, byte b) {
    }

    protected static int getShiftsForCofactor(BigInteger bigInteger0) {
    }

    public static BigInteger[] getSi(int v, int v1, BigInteger bigInteger0) {
    }

    public static BigInteger[] getSi(AbstractF2m eCCurve$AbstractF2m0) {
    }

    public static BigInteger getTw(byte b, int v) {
    }

    public static org.bouncycastle.math.ec.ECPoint.AbstractF2m multiplyFromTnaf(org.bouncycastle.math.ec.ECPoint.AbstractF2m eCPoint$AbstractF2m0, byte[] arr_b) {
    }

    public static org.bouncycastle.math.ec.ECPoint.AbstractF2m multiplyRTnaf(org.bouncycastle.math.ec.ECPoint.AbstractF2m eCPoint$AbstractF2m0, BigInteger bigInteger0) {
    }

    public static org.bouncycastle.math.ec.ECPoint.AbstractF2m multiplyTnaf(org.bouncycastle.math.ec.ECPoint.AbstractF2m eCPoint$AbstractF2m0, ZTauElement zTauElement0) {
    }

    public static BigInteger norm(byte b, ZTauElement zTauElement0) {
    }

    public static SimpleBigDecimal norm(byte b, SimpleBigDecimal simpleBigDecimal0, SimpleBigDecimal simpleBigDecimal1) {
    }

    public static ZTauElement partModReduction(BigInteger bigInteger0, int v, byte b, BigInteger[] arr_bigInteger, byte b1, byte b2) {
        BigInteger bigInteger1 = b1 == 1 ? arr_bigInteger[0].add(arr_bigInteger[1]) : arr_bigInteger[0].subtract(arr_bigInteger[1]);
        BigInteger bigInteger2 = Tnaf.getLucas(b1, v, ((byte)true))[1];
        ZTauElement zTauElement0 = Tnaf.round(Tnaf.approximateDivisionByN(bigInteger0, arr_bigInteger[0], bigInteger2, b, v, ((int)b2)), Tnaf.approximateDivisionByN(bigInteger0, arr_bigInteger[1], bigInteger2, b, v, ((int)b2)), b1);
        return new ZTauElement(bigInteger0.subtract(bigInteger1.multiply(zTauElement0.u)).subtract(BigInteger.valueOf(2L).multiply(arr_bigInteger[1]).multiply(zTauElement0.v)), arr_bigInteger[1].multiply(zTauElement0.u).subtract(arr_bigInteger[0].multiply(zTauElement0.v)));
    }

    public static ZTauElement round(SimpleBigDecimal simpleBigDecimal0, SimpleBigDecimal simpleBigDecimal1, byte b) {
    }

    public static org.bouncycastle.math.ec.ECPoint.AbstractF2m tau(org.bouncycastle.math.ec.ECPoint.AbstractF2m eCPoint$AbstractF2m0) {
    }

    public static byte[] tauAdicNaf(byte b, ZTauElement zTauElement0) {
        switch(b) {
            case -1: 
            case 1: {
                break;
            }
            default: {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
        }
        int v = Tnaf.norm(b, zTauElement0).bitLength();
        byte[] arr_b = new byte[(v <= 30 ? 34 : v + 4)];
        BigInteger bigInteger0 = zTauElement0.u;
        BigInteger bigInteger1 = zTauElement0.v;
        int v1 = 0;
        int v2 = 0;
        while(!bigInteger0.equals(ECConstants.ZERO) || !bigInteger1.equals(ECConstants.ZERO)) {
            if(bigInteger0.testBit(0)) {
                BigInteger bigInteger2 = bigInteger0.subtract(bigInteger1.shiftLeft(1)).mod(ECConstants.FOUR);
                arr_b[v2] = (byte)ECConstants.TWO.subtract(bigInteger2).intValue();
                bigInteger0 = arr_b[v2] == 1 ? bigInteger0.clearBit(0) : bigInteger0.add(ECConstants.ONE);
                v1 = v2;
            }
            else {
                arr_b[v2] = 0;
            }
            BigInteger bigInteger3 = bigInteger0.shiftRight(1);
            BigInteger bigInteger4 = b == 1 ? bigInteger1.add(bigInteger3) : bigInteger1.subtract(bigInteger3);
            ++v2;
            BigInteger bigInteger5 = bigInteger0.shiftRight(1).negate();
            bigInteger0 = bigInteger4;
            bigInteger1 = bigInteger5;
        }
        byte[] arr_b1 = new byte[v1 + 1];
        System.arraycopy(arr_b, 0, arr_b1, 0, v1 + 1);
        return arr_b1;
    }

    public static byte[] tauAdicWNaf(byte b, ZTauElement zTauElement0, byte b1, BigInteger bigInteger0, BigInteger bigInteger1, ZTauElement[] arr_zTauElement) {
        int v3;
        int v2;
        switch(b) {
            case -1: 
            case 1: {
                break;
            }
            default: {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
        }
        int v = Tnaf.norm(b, zTauElement0).bitLength();
        byte[] arr_b = new byte[(v <= 30 ? b1 + 34 : v + 4 + b1)];
        BigInteger bigInteger2 = bigInteger0.shiftRight(1);
        BigInteger bigInteger3 = zTauElement0.u;
        BigInteger bigInteger4 = zTauElement0.v;
        int v1 = 0;
        while(!bigInteger3.equals(ECConstants.ZERO) || !bigInteger4.equals(ECConstants.ZERO)) {
            if(bigInteger3.testBit(0)) {
                BigInteger bigInteger5 = bigInteger3.add(bigInteger4.multiply(bigInteger1)).mod(bigInteger0);
                if(bigInteger5.compareTo(bigInteger2) >= 0) {
                    bigInteger5 = bigInteger5.subtract(bigInteger0);
                }
                byte b2 = (byte)bigInteger5.intValue();
                arr_b[v1] = b2;
                if(b2 < 0) {
                    v2 = (byte)(-b2);
                    v3 = 0;
                }
                else {
                    v2 = b2;
                    v3 = 1;
                }
                if(v3 == 0) {
                    bigInteger3 = bigInteger3.add(arr_zTauElement[v2].u);
                    bigInteger4 = bigInteger4.add(arr_zTauElement[v2].v);
                }
                else {
                    bigInteger3 = bigInteger3.subtract(arr_zTauElement[v2].u);
                    bigInteger4 = bigInteger4.subtract(arr_zTauElement[v2].v);
                }
            }
            else {
                arr_b[v1] = 0;
            }
            BigInteger bigInteger6 = bigInteger3.shiftRight(1);
            BigInteger bigInteger7 = b == 1 ? bigInteger4.add(bigInteger6) : bigInteger4.subtract(bigInteger6);
            ++v1;
            BigInteger bigInteger8 = bigInteger3.shiftRight(1).negate();
            bigInteger3 = bigInteger7;
            bigInteger4 = bigInteger8;
        }
        return arr_b;
    }
}

