package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class NafL2RMultiplier extends AbstractECMultiplier {
    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
        int[] arr_v = WNafUtil.generateCompactNaf(bigInteger0);
        ECPoint eCPoint1 = eCPoint0.normalize();
        ECPoint eCPoint2 = eCPoint1.negate();
        ECPoint eCPoint3 = eCPoint0.getCurve().getInfinity();
        int v = arr_v.length;
        while(true) {
            --v;
            if(v < 0) {
                return eCPoint3;
            }
            int v1 = arr_v[v];
            eCPoint3 = eCPoint3.twicePlus((v1 >> 16 >= 0 ? eCPoint1 : eCPoint2)).timesPow2(v1 & 0xFFFF);
        }
        return eCPoint3;
    }
}

