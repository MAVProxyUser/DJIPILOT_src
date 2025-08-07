package com.amap.api.mapcore.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import com.amap.api.location.AMapLocationClient;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

public class fi {
    Context a;
    Inner_3dMap_locationManagerBase b;
    Object c;
    boolean d;
    kb e;
    gm f;

    public fi(Context context0) {
    }

    private void a(Context context0) {
        ComponentName componentName0;
        if(context0 == null) {
            throw new IllegalArgumentException("Context参数不能为null");
        }
        try {
            this.a = context0.getApplicationContext();
        }
        catch(Throwable throwable0) {
            goto label_22;
        }
        try {
            Class class0 = AMapLocationClient.class;
            componentName0 = new ComponentName(this.a, "com.amap.api.location.APSService");
        }
        catch(Throwable unused_ex) {
            goto label_11;
        }
        ServiceInfo serviceInfo0 = null;
        try {
            serviceInfo0 = this.a.getPackageManager().getServiceInfo(componentName0, 0x80);
        }
        catch(Throwable unused_ex) {
        }
        if(class0 != null && serviceInfo0 != null) {
            try {
                this.d = true;
                goto label_14;
            }
            catch(Throwable unused_ex) {
            }
            try {
            label_11:
                this.d = false;
            label_14:
                if(this.d) {
                    this.c = new AMapLocationClient(this.a);
                    return;
                }
                this.b = fi.b(this.a);
                return;
            }
            catch(Throwable throwable0) {
            }
        }
        else {
            goto label_14;
        }
    label_22:
        jv.a(throwable0, "AMapLocationClient", "AMapLocationClient 1");
    }

    public void a() {
    }

    public void a(Inner_3dMap_locationListener inner_3dMap_locationListener0) {
    }

    public void a(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    private static Inner_3dMap_locationManagerBase b(Context context0) {
    }

    public void b() {
        try {
            if(this.d) {
                ((AMapLocationClient)this.c).stopLocation();
                return;
            }
            this.b.stopLocation();
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "AMapLocationClient", "stopLocation");
        }
    }

    public void c() {
        try {
            if(this.d) {
                ((AMapLocationClient)this.c).onDestroy();
            }
            else {
                this.b.destroy();
            }
            if(this.e != null) {
                this.e = null;
                return;
            }
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "AMapLocationClient", "onDestroy");
            return;
        }
    }
}

