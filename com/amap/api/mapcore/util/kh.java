package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;
import org.json.JSONArray;

public final class kh {
    public final class a extends Handler {
        final kh a;

        public a(Looper looper0) {
            super(looper0);
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    static final class b extends HandlerThread {
        public b(String s) {
            super(s);
        }

        @Override  // android.os.HandlerThread
        protected final void onLooperPrepared() {
        }

        @Override  // android.os.HandlerThread
        public final void run() {
        }
    }

    Context a;
    ka b;
    ki c;
    b d;
    Handler e;
    Handler f;
    boolean g;
    boolean h;
    Inner_3dMap_locationOption i;
    final int j;
    final int k;
    Object l;
    private static int m;
    private static boolean n;
    private JSONArray o;

    static {
    }

    public kh(Context context0, Handler handler0) {
    }

    private void a(Inner_3dMap_location inner_3dMap_location0) {
    }

    public final void a() {
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    final void b() {
        Inner_3dMap_location inner_3dMap_location0 = null;
        try {
            if((this.i.getLocationMode().equals(Inner_3dMap_Enum_LocationMode.Battery_Saving)) && (this.g)) {
                this.b.b();
                this.g = false;
            }
            if(this.b.c()) {
                inner_3dMap_location0 = this.b.d();
            }
            else if(!this.i.getLocationMode().equals(Inner_3dMap_Enum_LocationMode.Device_Sensors)) {
                inner_3dMap_location0 = this.c.a();
            }
            if(this.f != null && inner_3dMap_location0 != null) {
                Message message0 = Message.obtain();
                message0.obj = inner_3dMap_location0;
                message0.what = 1;
                this.f.sendMessage(message0);
            }
            this.a(inner_3dMap_location0);
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "LocationService", "doGetLocation");
        }
    }

    public final void c() {
    }

    public final void d() {
    }

    private void e() {
        this.d = new b("locServiceAction");
        this.d.setPriority(5);
        this.d.start();
        this.e = new a(this, this.d.getLooper());
    }

    private void f() {
    }

    private void g() {
    }

    private void h() {
    }

    private void i() {
    }

    private void j() {
    }
}

