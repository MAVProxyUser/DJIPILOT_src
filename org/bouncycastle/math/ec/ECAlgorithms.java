package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.endo.GLVEndomorphism;
import org.bouncycastle.math.field.FiniteField;

public class ECAlgorithms {
    static ECPoint implShamirsTrickJsf(ECPoint eCPoint0, BigInteger bigInteger0, ECPoint eCPoint1, BigInteger bigInteger1) {
    }

    static ECPoint implShamirsTrickWNaf(ECPoint eCPoint0, BigInteger bigInteger0, ECPoint eCPoint1, BigInteger bigInteger1) {
    }

    static ECPoint implShamirsTrickWNaf(ECPoint eCPoint0, BigInteger bigInteger0, ECPointMap eCPointMap0, BigInteger bigInteger1) {
    }

    private static ECPoint implShamirsTrickWNaf(ECPoint[] arr_eCPoint, ECPoint[] arr_eCPoint1, byte[] arr_b, ECPoint[] arr_eCPoint2, ECPoint[] arr_eCPoint3, byte[] arr_b1) {
        ECPoint eCPoint0 = arr_eCPoint[0].getCurve().getInfinity();
        int v = Math.max(arr_b.length, arr_b1.length) - 1;
        ECPoint eCPoint1 = eCPoint0;
        int v1 = 0;
        while(v >= 0) {
            int v2 = v < arr_b.length ? arr_b[v] : 0;
            int v3 = v < arr_b1.length ? arr_b1[v] : 0;
            if((v2 | v3) == 0) {
                ++v1;
            }
            else {
                ECPoint eCPoint2 = v2 == 0 ? eCPoint0 : eCPoint0.add((v2 >= 0 ? arr_eCPoint : arr_eCPoint1)[Math.abs(v2) >>> 1]);
                if(v3 != 0) {
                    eCPoint2 = eCPoint2.add((v3 >= 0 ? arr_eCPoint2 : arr_eCPoint3)[Math.abs(v3) >>> 1]);
                }
                if(v1 > 0) {
                    eCPoint1 = eCPoint1.timesPow2(v1);
                    v1 = 0;
                }
                eCPoint1 = eCPoint1.twicePlus(eCPoint2);
            }
            --v;
        }
        return v1 <= 0 ? eCPoint1 : eCPoint1.timesPow2(v1);
    }

    static ECPoint implSumOfMultiplies(ECPoint[] arr_eCPoint, ECPointMap eCPointMap0, BigInteger[] arr_bigInteger) {
    }

    static ECPoint implSumOfMultiplies(ECPoint[] arr_eCPoint, BigInteger[] arr_bigInteger) {
    }

    private static ECPoint implSumOfMultiplies(boolean[] arr_z, WNafPreCompInfo[] arr_wNafPreCompInfo, byte[][] arr2_b) {
    }

    static ECPoint implSumOfMultipliesGLV(ECPoint[] arr_eCPoint, BigInteger[] arr_bigInteger, GLVEndomorphism gLVEndomorphism0) {
        BigInteger bigInteger0 = arr_eCPoint[0].getCurve().getOrder();
        int v1 = arr_eCPoint.length << 1;
        BigInteger[] arr_bigInteger1 = new BigInteger[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr_eCPoint.length; ++v2) {
            BigInteger[] arr_bigInteger2 = gLVEndomorphism0.decomposeScalar(arr_bigInteger[v2].mod(bigInteger0));
            int v4 = v3 + 1;
            arr_bigInteger1[v3] = arr_bigInteger2[0];
            v3 = v4 + 1;
            arr_bigInteger1[v4] = arr_bigInteger2[1];
        }
        ECPointMap eCPointMap0 = gLVEndomorphism0.getPointMap();
        if(gLVEndomorphism0.hasEfficientPointMap()) {
            return ECAlgorithms.implSumOfMultiplies(arr_eCPoint, eCPointMap0, arr_bigInteger1);
        }
        ECPoint[] arr_eCPoint1 = new ECPoint[v1];
        int v5 = 0;
        for(int v = 0; v < arr_eCPoint.length; ++v) {
            ECPoint eCPoint0 = arr_eCPoint[v];
            ECPoint eCPoint1 = eCPointMap0.map(eCPoint0);
            int v6 = v5 + 1;
            arr_eCPoint1[v5] = eCPoint0;
            v5 = v6 + 1;
            arr_eCPoint1[v6] = eCPoint1;
        }
        return ECAlgorithms.implSumOfMultiplies(arr_eCPoint1, arr_bigInteger1);
    }

    public static ECPoint importPoint(ECCurve eCCurve0, ECPoint eCPoint0) {
    }

    public static boolean isF2mCurve(ECCurve eCCurve0) {
    }

    public static boolean isF2mField(FiniteField finiteField0) {
    }

    public static boolean isFpCurve(ECCurve eCCurve0) {
    }

    public static boolean isFpField(FiniteField finiteField0) {
    }

    public static void montgomeryTrick(ECFieldElement[] arr_eCFieldElement, int v, int v1) {
    }

    public static void montgomeryTrick(ECFieldElement[] arr_eCFieldElement, int v, int v1, ECFieldElement eCFieldElement0) {
    }

    public static ECPoint referenceMultiply(ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    public static ECPoint shamirsTrick(ECPoint eCPoint0, BigInteger bigInteger0, ECPoint eCPoint1, BigInteger bigInteger1) {
    }

    public static ECPoint sumOfMultiplies(ECPoint[] arr_eCPoint, BigInteger[] arr_bigInteger) {
    }

    public static ECPoint sumOfTwoMultiplies(ECPoint eCPoint0, BigInteger bigInteger0, ECPoint eCPoint1, BigInteger bigInteger1) {
    }

    public static ECPoint validatePoint(ECPoint eCPoint0) {
    }
}

