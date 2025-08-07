package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.BaseHoleOptions;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IMapConfig;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.FPoint3;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.FileUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

public class eq {
    private static FPoint[] a;
    private static List b;
    private static List c;

    static {
    }

    public static double a(double f, double f1, double f2, double f3, double f4, double f5) {
    }

    public static double a(float f, double f1, double f2) {
        return 20.0 - Math.log(f2 / (f1 * ((double)f))) / 0.693147;
    }

    public static float a(float f, float f1) {
        if((f > 40.0f)) {
            if((f1 <= 15.0f)) {
                return f > 40.0f ? 40.0f : f;
            }
            if((f1 <= 16.0f)) {
                return f > 56.0f ? 56.0f : f;
            }
            if((f1 <= 17.0f)) {
                return f > 66.0f ? 66.0f : f;
            }
            int v = Float.compare(f1, 18.0f);
            if(v <= 0) {
                return f > 74.0f ? 74.0f : f;
            }
            int v1 = v > 0 ? 80 : 78;
            return f > ((float)v1) ? ((float)v1) : f;
        }
        return f;
    }

    private static float a(float f, float f1, double f2) {
    }

    private static float a(float f, float f1, float f2) {
    }

    public static float a(DPoint dPoint0, DPoint dPoint1) {
    }

    public static float a(IMapConfig iMapConfig0, float f) {
    }

    public static int a(int v, int v1) {
    }

    public static int a(int v, Bitmap bitmap0, int v1, int v2) {
    }

    public static int a(int v, Bitmap bitmap0, boolean z) {
    }

    public static int a(Bitmap bitmap0) {
        return eq.a(bitmap0, false);
    }

    public static int a(Bitmap bitmap0, boolean z) {
    }

    public static int a(Object[] arr_object) {
    }

    public static Bitmap a(int v, int v1, int v2, int v3) {
    }

    public static Bitmap a(Context context0, String s) {
    }

    public static Bitmap a(Bitmap bitmap0, float f) {
    }

    public static Bitmap a(View view0) {
    }

    public static Pair a(AbstractCameraUpdateMessage abstractCameraUpdateMessage0, IGLMapState iGLMapState0, IMapConfig iMapConfig0) {
    }

    public static Pair a(IMapConfig iMapConfig0, int v, int v1, int v2, int v3, int v4, int v5) {
    }

    public static Pair a(IMapConfig iMapConfig0, int v, int v1, int v2, int v3, LatLngBounds latLngBounds0, int v4, int v5) {
    }

    public static DPoint a(LatLng latLng0) {
    }

    private static IPoint a(IPoint iPoint0, IPoint iPoint1, IPoint iPoint2, IPoint iPoint3) {
    }

    private static FPoint3 a(FPoint fPoint0, FPoint fPoint1, FPoint3 fPoint30, FPoint3 fPoint31, int v) {
    }

    private static FPoint a(FPoint fPoint0, FPoint fPoint1, FPoint fPoint2, FPoint fPoint3) {
    }

    public static String a(int v) {
    }

    public static String a(Context context0) {
        File file0 = new File(FileUtil.getMapBaseStorage(context0), "data_v6");
        if(!file0.exists()) {
            file0.mkdir();
        }
        File file1 = new File(file0.toString() + "/");
        if(!file1.exists()) {
            file1.mkdir();
        }
        return file0.toString() + "/";
    }

    public static String a(File file0) {
    }

    public static String a(InputStream inputStream0) {
    }

    public static String a(String s) {
    }

    public static String a(String s, Object object0) {
    }

    public static String a(String[] arr_s) {
    }

    public static FloatBuffer a(float[] arr_f) {
        try {
            ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(arr_f.length * 4);
            byteBuffer0.order(ByteOrder.nativeOrder());
            FloatBuffer floatBuffer0 = byteBuffer0.asFloatBuffer();
            floatBuffer0.put(arr_f);
            floatBuffer0.position(0);
            return floatBuffer0;
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "Util", "makeFloatBuffer1");
            throwable0.printStackTrace();
            return null;
        }
    }

    public static FloatBuffer a(float[] arr_f, FloatBuffer floatBuffer0) {
    }

    public static List a(IPoint[] arr_iPoint, List list0, boolean z) {
    }

    public static List a(FPoint[] arr_fPoint, List list0, boolean z) {
    }

    public static void a(Rect rect0) {
    }

    public static void a(Drawable drawable0) {
    }

    public static void a(Throwable throwable0) {
    }

    public static boolean a() {
    }

    public static boolean a(double f, double f1, double f2, double f3, double f4, double f5, double f6, double f7) {
    }

    private static boolean a(int v, int v1, IPoint iPoint0, IPoint iPoint1) {
    }

    public static boolean a(Rect rect0, int v, int v1) {
    }

    public static boolean a(BaseHoleOptions baseHoleOptions0, LatLng latLng0) {
    }

    public static boolean a(CircleHoleOptions circleHoleOptions0, CircleHoleOptions circleHoleOptions1) {
    }

    public static boolean a(LatLng latLng0, List list0) {
        double f10;
        List list1 = list0;
        double f = latLng0.longitude;
        double f1 = latLng0.latitude;
        double f2 = latLng0.latitude;
        if(list0.size() < 3) {
            return false;
        }
        if(!((LatLng)list1.get(0)).equals(list1.get(list0.size() - 1))) {
            list1.add(list1.get(0));
        }
        int v = 0;
        int v1 = 0;
        while(v < list0.size() - 1) {
            double f3 = ((LatLng)list1.get(v)).longitude;
            double f4 = ((LatLng)list1.get(v)).latitude;
            double f5 = ((LatLng)list1.get(v + 1)).longitude;
            double f6 = ((LatLng)list1.get(v + 1)).latitude;
            double f7 = f5;
            double f8 = f4;
            double f9 = f3;
            if(eq.b(f, f1, f3, f8, f7, f6)) {
                return true;
            }
            if(Math.abs(f6 - f8) < 1.000000E-09) {
                f10 = f;
            }
            else if(!eq.b(f9, f8, f, f1, 180.0, f2)) {
                if(!eq.b(f7, f6, f, f1, 180.0, f2)) {
                    f10 = f;
                    if(eq.a(f9, f8, f7, f6, f, f1, 180.0, f2)) {
                        ++v1;
                    }
                }
                else if((f6 > f8)) {
                    ++v1;
                    f10 = f;
                }
                else {
                    f10 = f;
                }
            }
            else if((f8 > f6)) {
                ++v1;
                f10 = f;
            }
            else {
                f10 = f;
            }
            f = f10;
            f2 = f2;
            f1 = f1;
            ++v;
            list1 = list0;
        }
        return v1 % 2 != 0;
    }

    private static boolean a(IPoint iPoint0, IPoint iPoint1, IPoint iPoint2) {
    }

    private static boolean a(FPoint fPoint0, FPoint fPoint1, FPoint fPoint2) {
    }

    public static boolean a(FPoint fPoint0, FPoint[] arr_fPoint) {
        if(arr_fPoint == null) {
            return false;
        }
        for(int v = 0; v < arr_fPoint.length; v = (byte)(v + 1)) {
            if(!eq.a(fPoint0, arr_fPoint[v], arr_fPoint[(v + 1) % arr_fPoint.length])) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(List list0, int v, int v1) {
        if(v1 < 3) {
            return false;
        }
        int v2 = v1 - 1;
        double f = 0.0;
        for(int v3 = 0; v3 < v1; ++v3) {
            IPoint iPoint0 = (IPoint)list0.get(v2);
            IPoint iPoint1 = (IPoint)list0.get(v3);
            f += ((double)iPoint0.x) / 1000000.0 * (((double)iPoint1.y) / 1000000.0) - ((double)iPoint1.x) / 1000000.0 * (((double)iPoint0.y) / 1000000.0);
            v2 = v3;
        }
        return f < 0.0;
    }

    public static boolean a(List list0, CircleHoleOptions circleHoleOptions0) {
    }

    public static boolean a(List list0, PolygonHoleOptions polygonHoleOptions0) {
    }

    public static boolean a(List list0, List list1) {
    }

    public static byte[] a(byte[] arr_b, int v) {
    }

    public static byte[] a(byte[] arr_b, int v, int v1, boolean z) {
    }

    public static byte[] a(byte[] arr_b, int[] arr_v) {
    }

    public static int[] a(int v, int v1, int v2, int v3, IMapConfig iMapConfig0, IGLMapState iGLMapState0, int v4, int v5) {
    }

    public static FPoint[] a(IAMapDelegate iAMapDelegate0, boolean z) {
        int v1;
        int v;
        float f = iAMapDelegate0.getSkyHeight();
        if(z) {
            v = 100;
            v1 = 10;
        }
        else {
            v = 0;
            v1 = 0;
        }
        FPoint fPoint0 = FPoint.obtain();
        int v2 = (int)(f - ((float)v1));
        iAMapDelegate0.pixel2Map(-v, v2, fPoint0);
        eq.a[0].set(fPoint0.x, fPoint0.y);
        FPoint fPoint1 = FPoint.obtain();
        iAMapDelegate0.pixel2Map(iAMapDelegate0.getMapWidth() + v, v2, fPoint1);
        eq.a[1].set(fPoint1.x, fPoint1.y);
        FPoint fPoint2 = FPoint.obtain();
        iAMapDelegate0.pixel2Map(iAMapDelegate0.getMapWidth() + v, iAMapDelegate0.getMapHeight() + v, fPoint2);
        eq.a[2].set(fPoint2.x, fPoint2.y);
        FPoint fPoint3 = FPoint.obtain();
        iAMapDelegate0.pixel2Map(-v, iAMapDelegate0.getMapHeight() + v, fPoint3);
        eq.a[3].set(fPoint3.x, fPoint3.y);
        fPoint0.recycle();
        fPoint1.recycle();
        fPoint2.recycle();
        fPoint3.recycle();
        return eq.a;
    }

    public static float b(IMapConfig iMapConfig0, int v, int v1, int v2, int v3, int v4, int v5) {
    }

    public static int b(int v, Bitmap bitmap0, boolean z) {
    }

    public static String b(Context context0) {
    }

    public static List b(FPoint[] arr_fPoint, List list0, boolean z) {
    }

    public static void b(int v) {
    }

    public static void b(Bitmap bitmap0) {
    }

    public static void b(Rect rect0, int v, int v1) {
    }

    private static void b(View view0) {
        if((view0 instanceof ViewGroup)) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                eq.b(((ViewGroup)view0).getChildAt(v));
            }
        }
        else if((view0 instanceof TextView)) {
            ((TextView)view0).setHorizontallyScrolling(false);
        }
    }

    public static boolean b() {
    }

    public static boolean b(double f, double f1, double f2, double f3, double f4, double f5) {
        return ((Math.abs(eq.a(f, f1, f2, f3, f4, f5)) < 1.000000E-09)) && (((f - f2) * (f - f4) <= 0.0)) && (((f1 - f3) * (f1 - f5) <= 0.0));
    }

    public static boolean b(int v, int v1) {
    }

    public static boolean b(List list0, CircleHoleOptions circleHoleOptions0) {
        int v1;
        try {
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < list0.size(); ++v) {
                arrayList0.add(list0.get(v));
            }
            arrayList0.add(list0.get(0));
            ArrayList arrayList1 = new ArrayList();
            v1 = 0;
            while(true) {
            label_9:
                if(v1 >= arrayList0.size() || v1 + 1 >= arrayList0.size()) {
                    return false;
                }
                if(circleHoleOptions0.getRadius() >= ((double)AMapUtils.calculateLineDistance(circleHoleOptions0.getCenter(), ((LatLng)arrayList0.get(v1)))) || circleHoleOptions0.getRadius() >= ((double)AMapUtils.calculateLineDistance(circleHoleOptions0.getCenter(), ((LatLng)arrayList0.get(v1 + 1))))) {
                    return true;
                }
                arrayList1.clear();
                arrayList1.add(arrayList0.get(v1));
                arrayList1.add(arrayList0.get(v1 + 1));
                float f = AMapUtils.calculateLineDistance(circleHoleOptions0.getCenter(), ((LatLng)SpatialRelationUtil.calShortestDistancePoint(arrayList1, circleHoleOptions0.getCenter()).second));
                break;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "Util", "isPolygon2CircleIntersect");
            throwable0.printStackTrace();
            return false;
        }
        if((circleHoleOptions0.getRadius() >= ((double)f))) {
            return true;
        }
        ++v1;
        goto label_9;
    }

    private static boolean b(List list0, List list1) {
    }

    public static byte[] b(InputStream inputStream0) throws IOException {
    }

    public static String c(Context context0) {
    }

    public static boolean c() {
    }

    private static byte[] c(Bitmap bitmap0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean d() {
    }

    public static boolean d(Context context0) {
    }

    public static gm e() {
    }

    public static boolean e(Context context0) {
    }
}

