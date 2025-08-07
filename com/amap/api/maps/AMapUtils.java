package com.amap.api.maps;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.amap.api.mapcore.util.gc;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.NaviPara;
import com.amap.api.maps.model.PoiPara;
import com.amap.api.maps.model.RoutePara;
import java.util.List;
import java.util.Locale;

public class AMapUtils {
    static class a extends Thread {
        String a;
        Context b;

        public a(String s, Context context0) {
        }

        @Override
        public void run() {
        }
    }

    public static final int BUS_COMFORT;
    public static final int BUS_MONEY_LITTLE;
    public static final int BUS_NO_SUBWAY;
    public static final int BUS_TIME_FIRST;
    public static final int BUS_TRANSFER_LITTLE;
    public static final int BUS_WALK_LITTLE;
    public static final int DRIVING_AVOID_CONGESTION;
    public static final int DRIVING_DEFAULT;
    public static final int DRIVING_NO_HIGHWAY;
    public static final int DRIVING_NO_HIGHWAY_AVOID_CONGESTION;
    public static final int DRIVING_NO_HIGHWAY_AVOID_SHORT_MONEY;
    public static final int DRIVING_NO_HIGHWAY_SAVE_MONEY_AVOID_CONGESTION;
    public static final int DRIVING_SAVE_MONEY;
    public static final int DRIVING_SAVE_MONEY_AVOID_CONGESTION;
    public static final int DRIVING_SHORT_DISTANCE;

    private static String a(NaviPara naviPara0, Context context0) {
    }

    private static String a(PoiPara poiPara0, Context context0) {
    }

    private static void a(RoutePara routePara0, Context context0, int v) throws AMapException {
        if(AMapUtils.a(context0)) {
            if(AMapUtils.a(routePara0)) {
                try {
                    Intent intent0 = new Intent("android.intent.action.VIEW");
                    intent0.addFlags(0x10800000);
                    intent0.addCategory("android.intent.category.DEFAULT");
                    intent0.setData(Uri.parse(AMapUtils.b(routePara0, context0, v)));
                    intent0.setPackage("com.autonavi.minimap");
                    new a("oan", context0).start();
                    context0.startActivity(intent0);
                    return;
                }
                catch(Throwable unused_ex) {
                    throw new AMapException("移动设备上未安装高德地图或高德地图版本较旧");
                }
            }
            throw new AMapException("非法参数");
        }
        throw new AMapException("移动设备上未安装高德地图或高德地图版本较旧");
    }

    private static boolean a(Context context0) {
    }

    private static boolean a(RoutePara routePara0) {
    }

    private static String b(RoutePara routePara0, Context context0, int v) {
        String s = String.format(Locale.US, "androidamap://route?sourceApplication=%s&slat=%f&slon=%f&sname=%s&dlat=%f&dlon=%f&dname=%s&dev=0&t=%d", gc.b(context0), ((double)routePara0.getStartPoint().latitude), ((double)routePara0.getStartPoint().longitude), routePara0.getStartName(), ((double)routePara0.getEndPoint().latitude), ((double)routePara0.getEndPoint().longitude), routePara0.getEndName(), v);
        if(v == 1) {
            return s + "&m=" + routePara0.getTransitRouteStyle();
        }
        return v == 2 ? s + "&m=" + routePara0.getDrivingRouteStyle() : s;
    }

    public static float calculateArea(LatLng latLng0, LatLng latLng1) {
        if(latLng0 != null && latLng1 != null) {
            double f = (latLng1.longitude - latLng0.longitude) / 360.0;
            return (float)((Math.sin(latLng0.latitude * 3.141593 / 180.0) - Math.sin(latLng1.latitude * 3.141593 / 180.0)) * 255603946697905.53 * (f < 0.0 ? f + 1.0 : (latLng1.longitude - latLng0.longitude) / 360.0));
        }
        try {
            throw new AMapException("非法坐标值");
        }
        catch(AMapException aMapException0) {
            aMapException0.printStackTrace();
            return 0.0f;
        }
    }

    public static float calculateArea(List list0) {
    }

    public static float calculateLineDistance(LatLng latLng0, LatLng latLng1) {
    }

    public static void getLatestAMapApp(Context context0) {
    }

    public static void openAMapDrivingRoute(RoutePara routePara0, Context context0) throws AMapException {
    }

    public static void openAMapNavi(NaviPara naviPara0, Context context0) throws AMapException {
    }

    public static void openAMapPoiNearbySearch(PoiPara poiPara0, Context context0) throws AMapException {
    }

    public static void openAMapTransitRoute(RoutePara routePara0, Context context0) throws AMapException {
        AMapUtils.a(routePara0, context0, 1);
    }

    public static void openAMapWalkingRoute(RoutePara routePara0, Context context0) throws AMapException {
    }
}

