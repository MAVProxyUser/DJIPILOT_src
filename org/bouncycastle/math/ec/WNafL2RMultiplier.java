package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class WNafL2RMultiplier extends AbstractECMultiplier {
    protected int getWindowSize(int v) {
    }

    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
        ECPoint eCPoint2;
        int v = Math.max(2, Math.min(16, this.getWindowSize(bigInteger0.bitLength())));
        WNafPreCompInfo wNafPreCompInfo0 = WNafUtil.precompute(eCPoint0, v, true);
        ECPoint[] arr_eCPoint = wNafPreCompInfo0.getPreComp();
        ECPoint[] arr_eCPoint1 = wNafPreCompInfo0.getPreCompNeg();
        int[] arr_v = WNafUtil.generateCompactWindowNaf(v, bigInteger0);
        ECPoint eCPoint1 = eCPoint0.getCurve().getInfinity();
        int v1 = arr_v.length;
        if(v1 > 1) {
            --v1;
            int v2 = arr_v[v1];
            int v3 = v2 & 0xFFFF;
            int v4 = Math.abs(v2 >> 16);
            ECPoint[] arr_eCPoint2 = v2 >> 16 >= 0 ? arr_eCPoint : arr_eCPoint1;
            if(v4 << 2 < 1 << v) {
                int v5 = v - LongArray.bitLengths[v4];
                eCPoint2 = arr_eCPoint2[(1 << v - 1) - 1 >>> 1].add(arr_eCPoint2[((v4 ^ 1 << LongArray.bitLengths[v4] - 1) << v5) + 1 >>> 1]);
                v3 -= v5;
            }
            else {
                eCPoint2 = arr_eCPoint2[v4 >>> 1];
            }
            eCPoint1 = eCPoint2.timesPow2(v3);
        }
        while(v1 > 0) {
            --v1;
            int v6 = arr_v[v1];
            eCPoint1 = eCPoint1.twicePlus((v6 >> 16 >= 0 ? arr_eCPoint : arr_eCPoint1)[Math.abs(v6 >> 16) >>> 1]).timesPow2(v6 & 0xFFFF);
        }
        return eCPoint1;
    }
}

