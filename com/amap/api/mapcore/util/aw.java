package com.amap.api.mapcore.util;

import android.graphics.Rect;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.MultiPointItem;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class aw implements av {
    int A;
    private String B;
    private float[] C;
    private boolean D;
    private static int E;
    private ExecutorService F;
    private List G;
    private float[] H;
    BitmapDescriptor a;
    BitmapDescriptor b;
    float c;
    float d;
    float e;
    float f;
    float g;
    List h;
    ay i;
    au j;
    au k;
    List l;
    IPoint m;
    ax n;
    List o;
    float[] p;
    float[] q;
    float[] r;
    Rect s;
    au t;
    au u;
    int v;
    int w;
    float[] x;
    String y;
    String z;

    static {
    }

    public aw(MultiPointOverlayOptions multiPointOverlayOptions0, ax ax0) {
    }

    private static String a(String s) {
    }

    static List a(aw aw0) {
    }

    private void a(float f, float f1, float f2, float f3) {
    }

    private void a(MultiPointOverlayOptions multiPointOverlayOptions0) {
    }

    private void a(MapConfig mapConfig0) {
    }

    private float[] a() {
    }

    @Override  // com.amap.api.mapcore.util.av
    public void a(MapConfig mapConfig0, float[] arr_f, float[] arr_f1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void addItem(MultiPointItem multiPointItem0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void addItems(List list0) {
    }

    private au b() {
    }

    private void c() {
        if(this.F == null) {
            LinkedBlockingQueue linkedBlockingQueue0 = new LinkedBlockingQueue();
            this.F = new ThreadPoolExecutor(1, 2, 1L, TimeUnit.SECONDS, linkedBlockingQueue0, new ed("MultiPointOverlay"), new ThreadPoolExecutor.AbortPolicy());
        }
        for(Object object0: this.o) {
            at at0 = (at)object0;
            if(at0 == null || (at0.b())) {
                continue;
            }
            String s = at0.hashCode() + "";
            if(this.G.contains(s)) {
                continue;
            }
            this.G.add(s);
            this.F.execute(new Runnable(at0, s) {
                final at a;
                final String b;
                final aw c;

                {
                    aw.this = aw0;
                    this.a = at0;
                    this.b = s;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
    }

    private void d() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void destroy(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public String getId() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public MultiPointItem onClick(IPoint iPoint0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void remove(boolean z) {
        this.D = false;
        try {
            this.v = 0;
            this.w = 0;
            if(this.a != null) {
                this.a.recycle();
            }
            __monitor_enter(this);
        }
        catch(Throwable unused_ex) {
            return;
        }
        try {
            if(this.h != null) {
                this.h.clear();
                this.h = null;
            }
            __monitor_exit(this);
            goto label_15;
        label_12:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            goto label_12;
        }
        try {
            return;
        label_15:
            if(this.i != null) {
                this.i.a();
                this.i = null;
            }
            if(this.l != null) {
                this.l.clear();
            }
            if(this.F != null) {
                this.F.shutdownNow();
                this.F = null;
            }
            if(this.G != null) {
                this.G.clear();
            }
            if(this.o != null) {
                for(Object object0: this.o) {
                    at at0 = (at)object0;
                    if(at0 == null) {
                        continue;
                    }
                    at0.c();
                }
                this.o.clear();
            }
            if((z) && this.n != null) {
                this.n.a(this);
                this.n.d();
            }
            this.n = null;
            this.C = null;
            return;
        }
        catch(Throwable unused_ex) {
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void setAnchor(float f, float f1) {
        this.f = f;
        this.g = f1;
        this.d();
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void setVisible(boolean z) {
    }
}

