package com.amap.api.maps.utils;

import android.util.Pair;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.DPoint;
import java.util.List;

public class SpatialRelationUtil {
    public static final int A_CIRCLE_DEGREE;
    public static final int A_HALF_CIRCLE_DEGREE;
    public static final int MIN_OFFSET_DEGREE;
    public static final int MIN_POLYLINE_POINT_SIZE;

    public static Pair calShortestDistancePoint(List list0, LatLng latLng0) {
    }

    public static Pair calShortestDistancePoint(List list0, LatLng latLng0, float f, double f1) {
    }

    public static Pair calShortestDistancePoint(List list0, DPoint dPoint0) {
    }

    public static Pair calShortestDistancePoint(List list0, DPoint dPoint0, float f) {
        double f2;
        int v2;
        List list1 = list0;
        DPoint dPoint1 = dPoint0;
        if(list1 != null && dPoint1 != null && list0.size() != 0) {
            if(list0.size() < 2) {
                return null;
            }
            int v = list0.size();
            double f1 = 0.0;
            DPoint dPoint2 = (DPoint)list1.get(0);
            Pair pair0 = null;
            int v1 = 1;
            while(v1 <= v - 1) {
                DPoint dPoint3 = (DPoint)list1.get(v1);
                if(v1 == v - 1 && (dPoint3.equals(dPoint1))) {
                    return new Pair(v1, dPoint1);
                }
                if(SpatialRelationUtil.checkRotateIsMatch(dPoint2, dPoint3, f)) {
                    if(dPoint2.equals(dPoint1)) {
                        return new Pair(((int)(v1 - 1)), dPoint1);
                    }
                    v2 = v1;
                    Pair pair1 = SpatialRelationUtil.pointToSegDist(dPoint1.x, dPoint1.y, dPoint2.x, dPoint2.y, dPoint3.x, dPoint3.y);
                    if(pair0 == null) {
                        f2 = (double)(((Double)pair1.first));
                        pair0 = new Pair(((int)(v2 - 1)), pair1.second);
                    }
                    else if((f1 > ((double)(((Double)pair1.first))))) {
                        f2 = (double)(((Double)pair1.first));
                        pair0 = new Pair(((int)(v2 - 1)), pair1.second);
                    }
                    else {
                        f2 = f1;
                        pair0 = pair0;
                    }
                }
                else {
                    v2 = v1;
                    f2 = f1;
                }
                f1 = f2;
                dPoint2 = dPoint3;
                dPoint1 = dPoint0;
                v1 = v2 + 1;
                list1 = list0;
            }
            return pair0;
        }
        return null;
    }

    private static boolean checkRotateIsMatch(DPoint dPoint0, DPoint dPoint1, float f) {
    }

    private static Pair pointToSegDist(double f, double f1, double f2, double f3, double f4, double f5) {
    }
}

