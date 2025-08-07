package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;
import java.util.ArrayList;

public final class kd implements Inner_3dMap_locationManagerBase {
    static final class a extends HandlerThread {
        kd a;

        public a(String s, kd kd0) {
        }

        @Override  // android.os.HandlerThread
        protected final void onLooperPrepared() {
        }

        @Override  // android.os.HandlerThread
        public final void run() {
        }
    }

    Context a;
    ArrayList b;
    Object c;
    Handler d;
    a e;
    Handler f;
    Inner_3dMap_locationOption g;
    kh h;
    Inner_3dMap_Enum_LocationMode i;
    boolean j;

    public kd(Context context0) {
    }

    private Handler a(Looper looper0) {
    }

    private void a(int v) {
    }

    private void a(int v, Object object0, long v1) {
    }

    final void a() {
        try {
            if(this.j) {
                return;
            }
            this.j = true;
            this.a(1005, null, 0L);
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "MapLocationManager", "doStartLocation");
        }
    }

    final void a(Inner_3dMap_location inner_3dMap_location0) {
    }

    final void a(Inner_3dMap_locationListener inner_3dMap_locationListener0) {
    }

    final void a(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    final void b() {
    }

    final void b(Inner_3dMap_locationListener inner_3dMap_locationListener0) {
    }

    final void c() {
        try {
            this.j = false;
            this.a(1004);
            this.a(1005);
            if(this.h != null) {
                this.h.c();
                return;
            }
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "MapLocationManager", "doStopLocation");
            return;
        }
    }

    final void d() {
        this.c();
        kh kh0 = this.h;
        if(kh0 != null) {
            kh0.d();
        }
        ArrayList arrayList0 = this.b;
        if(arrayList0 != null) {
            arrayList0.clear();
            this.b = null;
        }
        this.f();
        if(this.e != null) {
            if(Build.VERSION.SDK_INT >= 18) {
                try {
                    jx.a(this.e, HandlerThread.class, "quitSafely", new Object[0]);
                }
                catch(Throwable unused_ex) {
                label_13:
                    this.e.quit();
                }
            }
            else {
                goto label_13;
            }
        }
        this.e = null;
        Handler handler0 = this.d;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
            this.d = null;
        }
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final void destroy() {
    }

    private void e() {
    }

    private void f() {
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final Inner_3dMap_location getLastKnownLocation() {
        return kb.a;
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final void setLocationListener(Inner_3dMap_locationListener inner_3dMap_locationListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final void setLocationOption(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final void startLocation() {
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final void stopLocation() {
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public final void unRegisterLocationListener(Inner_3dMap_locationListener inner_3dMap_locationListener0) {
    }
}

