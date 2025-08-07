package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class MontgomeryLadderMultiplier extends AbstractECMultiplier {
    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
        ECPoint[] arr_eCPoint = {eCPoint0.getCurve().getInfinity(), eCPoint0};
        int v = bigInteger0.bitLength();
        while(true) {
            --v;
            if(v < 0) {
                break;
            }
            int v1 = bigInteger0.testBit(v);
            arr_eCPoint[1 - v1] = arr_eCPoint[1 - v1].add(arr_eCPoint[v1]);
            arr_eCPoint[v1] = arr_eCPoint[v1].twice();
        }
        return arr_eCPoint[0];
    }
}

