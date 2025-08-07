package org.bouncycastle.math.ec;

public class FixedPointUtil {
    public static final String PRECOMP_NAME;

    public static int getCombSize(ECCurve eCCurve0) {
    }

    public static FixedPointPreCompInfo getFixedPointPreCompInfo(PreCompInfo preCompInfo0) {
    }

    public static FixedPointPreCompInfo precompute(ECPoint eCPoint0, int v) {
        ECCurve eCCurve0 = eCPoint0.getCurve();
        FixedPointPreCompInfo fixedPointPreCompInfo0 = FixedPointUtil.getFixedPointPreCompInfo(eCCurve0.getPreCompInfo(eCPoint0, "bc_fixed_point"));
        ECPoint[] arr_eCPoint = fixedPointPreCompInfo0.getPreComp();
        if(arr_eCPoint == null || arr_eCPoint.length < 1 << v) {
            int v1 = (FixedPointUtil.getCombSize(eCCurve0) + v - 1) / v;
            ECPoint[] arr_eCPoint1 = new ECPoint[v + 1];
            arr_eCPoint1[0] = eCPoint0;
            for(int v2 = 1; v2 < v; ++v2) {
                arr_eCPoint1[v2] = arr_eCPoint1[v2 - 1].timesPow2(v1);
            }
            arr_eCPoint1[v] = arr_eCPoint1[0].subtract(arr_eCPoint1[1]);
            eCCurve0.normalizeAll(arr_eCPoint1);
            ECPoint[] arr_eCPoint2 = new ECPoint[1 << v];
            arr_eCPoint2[0] = arr_eCPoint1[0];
            for(int v3 = v - 1; v3 >= 0; --v3) {
                ECPoint eCPoint1 = arr_eCPoint1[v3];
                for(int v4 = 1 << v3; v4 < 1 << v; v4 += 1 << v3 << 1) {
                    arr_eCPoint2[v4] = arr_eCPoint2[v4 - (1 << v3)].add(eCPoint1);
                }
            }
            eCCurve0.normalizeAll(arr_eCPoint2);
            fixedPointPreCompInfo0.setOffset(arr_eCPoint1[v]);
            fixedPointPreCompInfo0.setPreComp(arr_eCPoint2);
            fixedPointPreCompInfo0.setWidth(v);
            eCCurve0.setPreCompInfo(eCPoint0, "bc_fixed_point", fixedPointPreCompInfo0);
        }
        return fixedPointPreCompInfo0;
    }
}

