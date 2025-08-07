package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class WTauNafMultiplier extends AbstractECMultiplier {
    static final String PRECOMP_NAME;

    private static AbstractF2m multiplyFromWTnaf(AbstractF2m eCPoint$AbstractF2m0, byte[] arr_b, PreCompInfo preCompInfo0) {
        AbstractF2m[] arr_eCPoint$AbstractF2m;
        org.bouncycastle.math.ec.ECCurve.AbstractF2m eCCurve$AbstractF2m0 = (org.bouncycastle.math.ec.ECCurve.AbstractF2m)eCPoint$AbstractF2m0.getCurve();
        int v = eCCurve$AbstractF2m0.getA().toBigInteger().byteValue();
        if(preCompInfo0 != null && ((preCompInfo0 instanceof WTauNafPreCompInfo))) {
            arr_eCPoint$AbstractF2m = ((WTauNafPreCompInfo)preCompInfo0).getPreComp();
        }
        else {
            arr_eCPoint$AbstractF2m = Tnaf.getPreComp(eCPoint$AbstractF2m0, ((byte)v));
            WTauNafPreCompInfo wTauNafPreCompInfo0 = new WTauNafPreCompInfo();
            wTauNafPreCompInfo0.setPreComp(arr_eCPoint$AbstractF2m);
            eCCurve$AbstractF2m0.setPreCompInfo(eCPoint$AbstractF2m0, "bc_wtnaf", wTauNafPreCompInfo0);
        }
        AbstractF2m[] arr_eCPoint$AbstractF2m1 = new AbstractF2m[arr_eCPoint$AbstractF2m.length];
        for(int v1 = 0; v1 < arr_eCPoint$AbstractF2m.length; ++v1) {
            arr_eCPoint$AbstractF2m1[v1] = (AbstractF2m)arr_eCPoint$AbstractF2m[v1].negate();
        }
        AbstractF2m eCPoint$AbstractF2m1 = (AbstractF2m)eCPoint$AbstractF2m0.getCurve().getInfinity();
        int v2 = arr_b.length - 1;
        AbstractF2m eCPoint$AbstractF2m2 = eCPoint$AbstractF2m1;
        int v3 = 0;
        while(v2 >= 0) {
            ++v3;
            int v4 = arr_b[v2];
            if(v4 != 0) {
                eCPoint$AbstractF2m2 = (AbstractF2m)eCPoint$AbstractF2m2.tauPow(v3).add((v4 <= 0 ? arr_eCPoint$AbstractF2m1[-v4 >>> 1] : arr_eCPoint$AbstractF2m[v4 >>> 1]));
                v3 = 0;
            }
            --v2;
        }
        return v3 <= 0 ? eCPoint$AbstractF2m2 : eCPoint$AbstractF2m2.tauPow(v3);
    }

    @Override  // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    private AbstractF2m multiplyWTnaf(AbstractF2m eCPoint$AbstractF2m0, ZTauElement zTauElement0, PreCompInfo preCompInfo0, byte b, byte b1) {
    }
}

