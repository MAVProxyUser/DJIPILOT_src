package com.loc;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class a {
    final class com.loc.a.a extends Handler {
        final a a;

        public com.loc.a.a(Looper looper0) {
            super(looper0);
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    static final class b extends HandlerThread {
        public b(String s) {
        }

        @Override  // android.os.HandlerThread
        public final void run() {
        }
    }

    final class c extends Handler {
        final a a;

        public c(a a0) {
        }

        public c(a a0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    private static boolean A;
    er a;
    Context b;
    PendingIntent c;
    String d;
    GeoFenceListener e;
    volatile int f;
    ArrayList g;
    c h;
    Object i;
    Object j;
    com.loc.a.a k;
    b l;
    volatile boolean m;
    volatile boolean n;
    volatile boolean o;
    com.loc.b p;
    com.loc.c q;
    AMapLocationClient r;
    volatile AMapLocation s;
    long t;
    AMapLocationClientOption u;
    int v;
    AMapLocationListener w;
    final int x;
    volatile boolean y;
    private Object z;

    static {
    }

    public a(Context context0) {
    }

    static float a(DPoint dPoint0, List list0) {
    }

    private int a(List list0) {
    }

    private static Bundle a(GeoFence geoFence0, String s, String s1, int v, int v1) {
    }

    static void a(String s, int v, String s1, String[] arr_s) {
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("===========================================\n");
        stringBuffer0.append("              " + s + "                ");
        stringBuffer0.append("\n");
        stringBuffer0.append("-------------------------------------------\n");
        stringBuffer0.append("errorCode:" + v);
        stringBuffer0.append("\n");
        stringBuffer0.append("错误信息:" + s1);
        stringBuffer0.append("\n");
        if(arr_s.length > 0) {
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                stringBuffer0.append(arr_s[v1]);
                stringBuffer0.append("\n");
            }
        }
        stringBuffer0.append("===========================================\n");
        Log.i("fenceErrLog", stringBuffer0.toString());
    }

    private static boolean a(GeoFence geoFence0, int v) {
    }

    private static boolean a(AMapLocation aMapLocation0, GeoFence geoFence0) {
        Iterator iterator0;
        try {
            if((et.a(aMapLocation0)) && geoFence0 != null && geoFence0.getPointList() != null && !geoFence0.getPointList().isEmpty()) {
                switch(geoFence0.getType()) {
                    case 0: 
                    case 2: {
                        DPoint dPoint0 = geoFence0.getCenter();
                        float f = et.a(new double[]{dPoint0.getLatitude(), dPoint0.getLongitude(), aMapLocation0.getLatitude(), aMapLocation0.getLongitude()});
                        return f <= geoFence0.getRadius();
                    }
                    case 1: 
                    case 3: {
                        break;
                    }
                    default: {
                        return false;
                    }
                }
                iterator0 = geoFence0.getPointList().iterator();
                goto label_11;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Utils", "isInGeoFence");
        }
        return false;
    label_11:
        boolean z1 = false;
        try {
            while(true) {
            label_12:
                if(!iterator0.hasNext()) {
                    return z1;
                }
                Object object0 = iterator0.next();
                List list0 = (List)object0;
                boolean z2 = list0.size() >= 3 ? en.a(new DPoint(aMapLocation0.getLatitude(), aMapLocation0.getLongitude()), list0) : false;
                goto label_22;
            }
        }
        catch(Throwable throwable0) {
            z = z1;
        }
        en.a(throwable0, "Utils", "isInGeoFence");
        return z;
    label_22:
        if(!z2) {
            goto label_12;
        }
        z1 = true;
        goto label_12;
    }

    public final PendingIntent a(String s) {
    }

    final GeoFence a(Bundle bundle0, boolean z) {
        GeoFence geoFence0 = new GeoFence();
        ArrayList arrayList0 = new ArrayList();
        DPoint dPoint0 = new DPoint();
        if(z) {
            geoFence0.setType(1);
            arrayList0 = bundle0.getParcelableArrayList("pointList");
            if(arrayList0 != null) {
                dPoint0 = a.b(arrayList0);
            }
            geoFence0.setMaxDis2Center(a.b(dPoint0, arrayList0));
            geoFence0.setMinDis2Center(a.a(dPoint0, arrayList0));
        }
        else {
            geoFence0.setType(0);
            dPoint0 = (DPoint)bundle0.getParcelable("centerPoint");
            if(dPoint0 != null) {
                arrayList0.add(dPoint0);
            }
            float f = 1000.0f;
            float f1 = bundle0.getFloat("fenceRadius", 1000.0f);
            if(f1 > 0.0f) {
                f = f1;
            }
            geoFence0.setRadius(f);
            geoFence0.setMinDis2Center(f);
            geoFence0.setMaxDis2Center(f);
        }
        geoFence0.setActivatesAction(this.f);
        geoFence0.setCustomId(bundle0.getString("customId"));
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(arrayList0);
        geoFence0.setPointList(arrayList1);
        geoFence0.setCenter(dPoint0);
        geoFence0.setPendingIntentAction(this.d);
        geoFence0.setExpiration(-1L);
        geoFence0.setPendingIntent(this.c);
        geoFence0.setFenceId(com.loc.c.a());
        er er0 = this.a;
        if(er0 != null) {
            er0.a(this.b, 2);
        }
        return geoFence0;
    }

    public final void a() {
        try {
            this.o = false;
            this.a(10, null, 0L);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "GeoFenceManager", "removeGeoFence");
        }
    }

    public final void a(int v) {
    }

    final void a(int v, Bundle bundle0) {
    }

    final void a(int v, Bundle bundle0, long v1) {
    }

    final void a(Bundle bundle0) {
    }

    public final void a(GeoFenceListener geoFenceListener0) {
    }

    final void a(AMapLocation aMapLocation0) {
    }

    public final void a(DPoint dPoint0, float f, String s) {
    }

    public final void a(String s, String s1) {
    }

    public final void a(String s, String s1, DPoint dPoint0, float f, int v, String s2) {
    }

    public final void a(String s, String s1, String s2, int v, String s3) {
    }

    public final void a(String s, boolean z) {
    }

    public final void a(List list0, String s) {
    }

    public final boolean a(GeoFence geoFence0) {
    }

    static float b(DPoint dPoint0, List list0) {
    }

    private static DPoint b(List list0) {
    }

    private void b(int v, Bundle bundle0) {
    }

    private static boolean b(AMapLocation aMapLocation0, GeoFence geoFence0) {
    }

    final int b(GeoFence geoFence0) {
    }

    public final List b() {
        try {
            if(this.g == null) {
                this.g = new ArrayList();
            }
            return (ArrayList)this.g.clone();
        }
        catch(Throwable unused_ex) {
            return new ArrayList();
        }
    }

    final void b(int v) {
    }

    final void b(Bundle bundle0) {
    }

    final void c() {
    }

    final void c(int v) {
        Object object0;
        try {
            if(this.b != null) {
                object0 = this.z;
                __monitor_enter(object0);
                goto label_3;
            }
            return;
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
        try {
        label_3:
            if(this.c == null) {
                __monitor_exit(object0);
                return;
            }
            Intent intent0 = new Intent();
            intent0.putExtras(a.a(null, null, null, 4, v));
            this.c.send(this.b, 0, intent0);
            __monitor_exit(object0);
            return;
        label_12:
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            goto label_12;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        }
    label_15:
        en.a(throwable0, "GeoFenceManager", "resultRemindLocationError");
    }

    final void c(Bundle bundle0) {
    }

    final void c(GeoFence geoFence0) {
    }

    final void d() {
    }

    final void d(Bundle bundle0) {
        this.b(3, bundle0);
    }

    final void e() {
    }

    final void e(Bundle bundle0) {
    }

    final void f() {
        float f2;
        try {
            if(this.y) {
                return;
            }
            if(!et.a(this.s)) {
                return;
            }
            AMapLocation aMapLocation0 = this.s;
            ArrayList arrayList0 = this.g;
            if(aMapLocation0 != null && aMapLocation0.getErrorCode() == 0 && arrayList0 != null && !arrayList0.isEmpty()) {
                DPoint dPoint0 = new DPoint(aMapLocation0.getLatitude(), aMapLocation0.getLongitude());
                float f = 3.402823E+38f;
                for(Object object0: arrayList0) {
                    GeoFence geoFence0 = (GeoFence)object0;
                    if(!geoFence0.isAble()) {
                        continue;
                    }
                    float f1 = et.a(dPoint0, geoFence0.getCenter());
                    if(((f1 > geoFence0.getMinDis2Center())) && ((f1 < geoFence0.getMaxDis2Center()))) {
                        f2 = 0.0f;
                        goto label_26;
                    }
                    if((f1 > geoFence0.getMaxDis2Center())) {
                        f = Math.min(f, f1 - geoFence0.getMaxDis2Center());
                    }
                    if(!(f1 < geoFence0.getMinDis2Center())) {
                        continue;
                    }
                    f = Math.min(f, geoFence0.getMinDis2Center() - f1);
                }
                f2 = f;
            }
            else {
                f2 = 3.402823E+38f;
            }
        label_26:
            if(f2 == 3.402823E+38f) {
                return;
            }
            if((f2 < 1000.0f)) {
                this.b(7);
                Bundle bundle0 = new Bundle();
                bundle0.putLong("interval", 2000L);
                this.a(8, bundle0, 500L);
                return;
            }
            if((f2 < 5000.0f)) {
                this.e();
                this.b(7);
                this.a(7, null, 10000L);
                return;
            }
            this.e();
            this.b(7);
            this.a(7, null, ((long)((f2 - 4000.0f) / 100.0f * 1000.0f)));
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    final void f(Bundle bundle0) {
        try {
            if(this.g != null) {
                GeoFence geoFence0 = (GeoFence)bundle0.getParcelable("fc");
                if(this.g.contains(geoFence0)) {
                    this.g.remove(geoFence0);
                }
                if(this.g.size() <= 0) {
                    this.c();
                    return;
                }
                this.d();
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    public final void g() {
    }

    final void h() {
    }

    public final void i() {
    }

    public final boolean j() {
    }

    private void k() {
    }

    final class com.loc.a.1 implements AMapLocationListener {
        final a a;

        com.loc.a.1(a a0) {
        }

        @Override  // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation0) {
        }
    }

}

