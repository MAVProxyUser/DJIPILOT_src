package org.bouncycastle.math.ec;

import java.math.BigInteger;

public abstract class WNafUtil {
    private static final int[] DEFAULT_WINDOW_SIZE_CUTOFFS;
    private static final byte[] EMPTY_BYTES;
    private static final int[] EMPTY_INTS;
    private static final ECPoint[] EMPTY_POINTS;
    public static final String PRECOMP_NAME;

    static {
        WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS = new int[]{13, 41, 0x79, 337, 897, 0x901};
        WNafUtil.EMPTY_BYTES = new byte[0];
        WNafUtil.EMPTY_INTS = new int[0];
        WNafUtil.EMPTY_POINTS = new ECPoint[0];
    }

    public static int[] generateCompactNaf(BigInteger bigInteger0) {
    }

    public static int[] generateCompactWindowNaf(int v, BigInteger bigInteger0) {
    }

    public static byte[] generateJSF(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public static byte[] generateNaf(BigInteger bigInteger0) {
    }

    public static byte[] generateWindowNaf(int v, BigInteger bigInteger0) {
    }

    public static int getNafWeight(BigInteger bigInteger0) {
    }

    public static WNafPreCompInfo getWNafPreCompInfo(ECPoint eCPoint0) {
    }

    public static WNafPreCompInfo getWNafPreCompInfo(PreCompInfo preCompInfo0) {
        return preCompInfo0 == null || !(preCompInfo0 instanceof WNafPreCompInfo) ? new WNafPreCompInfo() : ((WNafPreCompInfo)preCompInfo0);
    }

    public static int getWindowSize(int v) {
    }

    public static int getWindowSize(int v, int[] arr_v) {
    }

    public static ECPoint mapPointWithPrecomp(ECPoint eCPoint0, int v, boolean z, ECPointMap eCPointMap0) {
    }

    public static WNafPreCompInfo precompute(ECPoint eCPoint0, int v, boolean z) {
    }

    private static ECPoint[] resizeTable(ECPoint[] arr_eCPoint, int v) {
    }

    private static byte[] trim(byte[] arr_b, int v) {
    }

    private static int[] trim(int[] arr_v, int v) {
    }
}

