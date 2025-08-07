package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import com.amap.api.maps.model.CameraPosition;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.ae.gmap.listener.AMapWidgetListener;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;

public class fd extends ViewGroup implements IInfoWindowAction {
    public static class a extends ViewGroup.LayoutParams {
        public FPoint a;
        public int b;
        public int c;
        public int d;

        public a(int v, int v1, FPoint fPoint0, int v2, int v3, int v4) {
            super(v, v1);
            this.a = null;
            this.b = 0;
            this.c = 0;
            this.d = 51;
            this.a = fPoint0;
            this.b = v2;
            this.c = v3;
            this.d = v4;
        }
    }

    fe a;
    ar b;
    private IAMapDelegate c;
    private Context d;
    private fg e;
    private fc f;
    private fa g;
    private ff h;
    private ez i;
    private fb j;
    private fh k;
    private View l;
    private BaseOverlayImp m;
    private Drawable n;
    private boolean o;
    private View p;
    private boolean q;
    private boolean r;

    public fd(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    static View a(fd fd0, View view0) {
    }

    private View a(BaseOverlayImp baseOverlayImp0) throws RemoteException {
    }

    static ff a(fd fd0) {
        return fd0.h;
    }

    private void a(Context context0) {
        this.e = new fg(context0, this.c);
        this.h = new ff(context0, this.c);
        this.j = new fb(context0);
        this.k = new fh(context0, this.c);
        this.f = new fc(context0, this.c);
        this.g = new fa(context0, this.c);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-1, -1);
        this.addView(this.e, viewGroup$LayoutParams0);
        this.addView(this.h, viewGroup$LayoutParams0);
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = new ViewGroup.LayoutParams(-2, -2);
        this.addView(this.j, viewGroup$LayoutParams1);
        a fd$a0 = new a(-2, -2, new FPoint(0.0f, 0.0f), 0, 0, 83);
        this.addView(this.k, fd$a0);
        a fd$a1 = new a(-2, -2, FPoint.obtain(0.0f, 0.0f), 0, 0, 83);
        this.addView(this.f, fd$a1);
        a fd$a2 = new a(-2, -2, FPoint.obtain(0.0f, 0.0f), 0, 0, 51);
        this.addView(this.g, fd$a2);
        this.g.setVisibility(8);
        com.amap.api.mapcore.util.fd.1 fd$10 = new AMapWidgetListener() {
            final fd a;

            @Override  // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public void invalidateCompassView() {

                class com.amap.api.mapcore.util.fd.1.2 implements Runnable {
                    final com.amap.api.mapcore.util.fd.1 a;

                    com.amap.api.mapcore.util.fd.1.2(com.amap.api.mapcore.util.fd.1 fd$10) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public void invalidateScaleView() {

                class com.amap.api.mapcore.util.fd.1.1 implements Runnable {
                    final com.amap.api.mapcore.util.fd.1 a;

                    com.amap.api.mapcore.util.fd.1.1(com.amap.api.mapcore.util.fd.1 fd$10) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public void invalidateZoomController(float f) {

                class com.amap.api.mapcore.util.fd.1.3 implements Runnable {
                    final float a;
                    final com.amap.api.mapcore.util.fd.1 b;

                    com.amap.api.mapcore.util.fd.1.3(com.amap.api.mapcore.util.fd.1 fd$10, float f) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public void setFrontViewVisibility(boolean z) {
            }
        };
        this.c.setMapWidgetListener(fd$10);
        try {
            if(!this.c.getUiSettings().isMyLocationButtonEnabled()) {
                this.f.setVisibility(8);
                return;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "AMapDelegateImpGLSurfaceView", "locationView gone");
            throwable0.printStackTrace();
            return;
        }
    }

    private void a(View view0, int v, int v1) throws RemoteException {
        int v3;
        int v2;
        if(view0 == null) {
            return;
        }
        View view1 = this.l;
        if(view1 != null) {
            if(view0 == view1) {
                return;
            }
            view1.clearFocus();
            this.removeView(this.l);
        }
        this.l = view0;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.l.getLayoutParams();
        this.l.setDrawingCacheEnabled(true);
        this.l.setDrawingCacheQuality(0);
        this.m.getRect();
        if(viewGroup$LayoutParams0 == null) {
            v3 = -2;
            v2 = -2;
        }
        else {
            v2 = viewGroup$LayoutParams0.height;
            v3 = viewGroup$LayoutParams0.width;
        }
        a fd$a0 = new a(v3, v2, this.m.getGeoPosition(), v, v1, 81);
        this.addView(this.l, fd$a0);
    }

    private void a(View view0, int v, int v1, int v2, int v3, int v4) {
    }

    private void a(View view0, int v, int v1, int[] arr_v) {
    }

    private void a(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    private void a(View view0, a fd$a0) {
        int[] arr_v = new int[2];
        this.a(view0, fd$a0.width, fd$a0.height, arr_v);
        if((view0 instanceof fh)) {
            this.a(view0, arr_v[0], arr_v[1], this.getWidth() - arr_v[0], this.getHeight(), fd$a0.d);
            return;
        }
        if((view0 instanceof fc)) {
            this.a(view0, arr_v[0], arr_v[1], this.getWidth() - arr_v[0], arr_v[1], fd$a0.d);
            return;
        }
        if((view0 instanceof fa)) {
            this.a(view0, arr_v[0], arr_v[1], 0, 0, fd$a0.d);
            return;
        }
        if(fd$a0.a != null) {
            IPoint iPoint0 = IPoint.obtain();
            MapConfig mapConfig0 = this.c.getMapConfig();
            GLMapState gLMapState0 = this.c.getMapProjection();
            if(mapConfig0 != null && gLMapState0 != null) {
                FPoint fPoint0 = FPoint.obtain();
                gLMapState0.p20ToScreenPoint(((int)fd$a0.a.x), ((int)fd$a0.a.y), fPoint0);
                iPoint0.x = (int)fPoint0.x;
                iPoint0.y = (int)fPoint0.y;
                fPoint0.recycle();
            }
            iPoint0.x += fd$a0.b;
            iPoint0.y += fd$a0.c;
            this.a(view0, arr_v[0], arr_v[1], iPoint0.x, iPoint0.y, fd$a0.d);
            iPoint0.recycle();
        }
    }

    public float a(int v) {
    }

    public Point a() {
    }

    public void a(Canvas canvas0) {
    }

    public void a(com.amap.api.mapcore.util.fb.a fb$a0) {
    }

    public void a(CameraPosition cameraPosition0) {
        if(this.e == null) {
            this.a.a(this, new Object[]{cameraPosition0});
            return;
        }
        if(!this.c.getUiSettings().isLogoEnable()) {
            return;
        }
        if(this.c.getMaskLayerType() == -1) {
            this.e.setVisibility(0);
        }
    }

    public void a(Boolean boolean0) {
    }

    public void a(Float float0) {
        fh fh0 = this.k;
        if(fh0 == null) {
            this.a.a(this, new Object[]{float0});
            return;
        }
        if(fh0 != null) {
            fh0.a(float0.floatValue());
        }
    }

    public void a(Integer integer0) {
    }

    public void a(Integer integer0, Float float0) {
        if(this.e != null) {
            this.a.a(this, new Object[]{integer0, float0});
            return;
        }
    }

    public void a(String s, Boolean boolean0, Integer integer0) {
    }

    static fa b(fd fd0) {
        return fd0.g;
    }

    public void b(Boolean boolean0) {
        fh fh0 = this.k;
        if(fh0 == null) {
            this.a.a(this, new Object[]{boolean0});
            return;
        }
        fh0.a(boolean0.booleanValue());
    }

    public void b(Integer integer0) {
    }

    public boolean b() {
    }

    static fh c(fd fd0) {
    }

    public void c() {
        fg fg0 = this.e;
        if(fg0 == null) {
            this.a.a(this, new Object[0]);
            return;
        }
        if(fg0 != null) {
            fg0.d();
        }
    }

    public void c(Boolean boolean0) {
        if(this.f == null) {
            this.a.a(this, new Object[]{boolean0});
            return;
        }
        if(boolean0.booleanValue()) {
            this.f.setVisibility(0);
            return;
        }
        this.f.setVisibility(8);
    }

    public void c(Integer integer0) {
        fg fg0 = this.e;
        if(fg0 == null) {
            this.a.a(this, new Object[]{integer0});
            return;
        }
        if(fg0 != null) {
            fg0.b(integer0.intValue());
            this.m();
        }
    }

    static View d(fd fd0) {
    }

    public ez d() {
    }

    public void d(Boolean boolean0) {
    }

    public void d(Integer integer0) {
    }

    static Drawable e(fd fd0) {
        return fd0.n;
    }

    public fb e() {
    }

    public void e(Boolean boolean0) {
    }

    public fc f() {
    }

    public void f(Boolean boolean0) {
        fg fg0 = this.e;
        int v = 0;
        if(fg0 == null) {
            this.a.a(this, new Object[]{boolean0});
            return;
        }
        if(!boolean0.booleanValue()) {
            v = 8;
        }
        fg0.setVisibility(v);
    }

    public fg g() {
    }

    public void g(Boolean boolean0) {
        fg fg0 = this.e;
        if(fg0 == null) {
            this.a.a(this, new Object[]{boolean0});
            return;
        }
        if(fg0 != null && (boolean0.booleanValue())) {
            this.e.a(true);
            return;
        }
        fg fg1 = this.e;
        if(fg1 != null) {
            fg1.a(false);
        }
    }

    public void h() {
    }

    public void h(Boolean boolean0) {
        fc fc0 = this.f;
        if(fc0 == null) {
            this.a.a(this, new Object[]{boolean0});
            return;
        }
        fc0.a(boolean0.booleanValue());
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void hideInfoWindow() {

        class com.amap.api.mapcore.util.fd.2 implements Runnable {
            final fd a;

            com.amap.api.mapcore.util.fd.2() {
                fd.this = fd0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void i() {
    }

    public void i(Boolean boolean0) {
        fb fb0 = this.j;
        if(fb0 == null) {
            this.a.a(this, new Object[]{boolean0});
            return;
        }
        fb0.a(boolean0.booleanValue());
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public boolean isInfoWindowShown() {
    }

    public void j() {
    }

    public void j(Boolean boolean0) {
    }

    public void k() {
    }

    public void l() {
        if(this.r) {
            Context context0 = this.d;
            if(context0 != null) {
                this.a(context0);
                fe fe0 = this.a;
                if(fe0 != null) {
                    fe0.a();
                }
            }
        }
    }

    private void m() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public boolean onInfoWindowTap(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        try {
            int v4 = this.getChildCount();
            for(int v5 = 0; v5 < v4; ++v5) {
                View view0 = this.getChildAt(v5);
                if(view0 != null) {
                    if((view0.getLayoutParams() instanceof a)) {
                        this.a(view0, ((a)view0.getLayoutParams()));
                    }
                    else {
                        this.a(view0, view0.getLayoutParams());
                    }
                }
            }
            if(this.e != null) {
                this.e.d();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void redrawInfoWindow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void setInfoWindowAdapterManager(ar ar0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void showInfoWindow(BaseOverlayImp baseOverlayImp0) {
    }
}

