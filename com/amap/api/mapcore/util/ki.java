package com.amap.api.mapcore.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

public final class ki {
    final class a extends BroadcastReceiver {
        final ki a;

        private a(ki ki0) {
        }

        a(ki ki0, byte b) {
        }

        @Override  // android.content.BroadcastReceiver
        public final void onReceive(Context context0, Intent intent0) {
        }
    }

    Context a;
    boolean b;
    String c;
    long d;
    private jp e;
    private ky f;
    private a g;
    private jr h;
    private ConnectivityManager i;
    private jt j;
    private StringBuilder k;
    private Inner_3dMap_locationOption l;
    private kg m;
    private final String n;
    private final String o;

    public ki(Context context0) {
    }

    static jp a(ki ki0) {
        return ki0.e;
    }

    private static kg a(kg kg0) {
    }

    private void a(Context context0) {
    }

    private boolean a(long v) {
    }

    public final Inner_3dMap_location a() {
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    public final void b() {
        this.b = false;
        this.c = null;
        try {
            if(this.a != null && this.g != null) {
                this.a.unregisterReceiver(this.g);
            }
            if(this.f != null) {
                this.f.h();
            }
            if(this.e != null) {
                this.e.h();
            }
        }
        catch(Throwable unused_ex) {
            this.g = null;
            return;
        }
        this.g = null;
    }

    private void c() {
    }

    private kg d() throws Exception {
    }
}

