package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class NafR2LMultiplier extends AbstractECMultiplier {
    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
        int[] arr_v = WNafUtil.generateCompactNaf(bigInteger0);
        ECPoint eCPoint1 = eCPoint0.getCurve().getInfinity();
        int v = 0;
        ECPoint eCPoint2 = eCPoint0;
        for(int v1 = 0; v < arr_v.length; v1 = 1) {
            int v2 = arr_v[v];
            eCPoint2 = eCPoint2.timesPow2(v1 + (v2 & 0xFFFF));
            eCPoint1 = eCPoint1.add((v2 >> 16 >= 0 ? eCPoint2 : eCPoint2.negate()));
            ++v;
        }
        return eCPoint1;
    }
}

