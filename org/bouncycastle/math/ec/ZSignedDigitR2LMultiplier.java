package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class ZSignedDigitR2LMultiplier extends AbstractECMultiplier {
    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
        ECPoint eCPoint1 = eCPoint0.getCurve().getInfinity();
        int v = bigInteger0.bitLength();
        int v1 = bigInteger0.getLowestSetBit();
        ECPoint eCPoint2;
        for(eCPoint2 = eCPoint0.timesPow2(v1); true; eCPoint2 = eCPoint2.twice()) {
            ++v1;
            if(v1 >= v) {
                break;
            }
            eCPoint1 = eCPoint1.add((bigInteger0.testBit(v1) ? eCPoint2 : eCPoint2.negate()));
        }
        return eCPoint1.add(eCPoint2);
    }
}

