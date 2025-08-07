package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.animation.GLAnimation;
import com.autonavi.amap.mapcore.interfaces.IInfoWindowManager;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction;
import com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.nio.FloatBuffer;

public class da implements IInfoWindowManager, IInfoWindowAction, IOverlayDelegate {
    static class a extends dd {
        int a;
        int b;
        int c;

        a(String s) {
        }
    }

    private boolean A;
    private Bitmap B;
    private Bitmap C;
    private Bitmap D;
    private Bitmap E;
    private boolean F;
    private boolean G;
    private GLAnimation H;
    private GLAnimation I;
    private boolean J;
    private boolean K;
    IAMapDelegate a;
    float[] b;
    a c;
    float[] d;
    long e;
    ar f;
    private Context g;
    private BaseOverlayImp h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private FPoint n;
    private FloatBuffer o;
    private String p;
    private boolean q;
    private FloatBuffer r;
    private float s;
    private float t;
    private boolean u;
    private Bitmap v;
    private Bitmap w;
    private Rect x;
    private float y;
    private int z;

    public da(IAMapDelegate iAMapDelegate0, Context context0) {
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.o = null;
        this.q = true;
        this.s = 0.5f;
        this.t = 1.0f;
        this.x = new Rect();
        this.y = 0.0f;
        this.A = true;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = false;
        this.a = null;
        this.G = false;
        this.b = new float[12];
        this.d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.e = 0L;
        this.J = false;
        this.K = true;
        this.g = context0;
        this.a = iAMapDelegate0;
        this.p = this.getId();
    }

    private Bitmap a(View view0) {
    }

    static GLAnimation a(da da0) {
    }

    private void a(int v, FloatBuffer floatBuffer0, FloatBuffer floatBuffer1) {
    }

    static boolean a(da da0, boolean z) {
    }

    public void a(Bitmap bitmap0) {
        synchronized(this) {
            if(bitmap0 != null && !bitmap0.isRecycled()) {
                this.B = bitmap0;
            }
        }
    }

    public void a(FPoint fPoint0) {
    }

    public void a(boolean z) {
    }

    public boolean a() {
    }

    public boolean a(int v, int v1) {
    }

    static void b(da da0, boolean z) {
        da0.b(z);
    }

    private void b(boolean z) {
    }

    public int b() {
    }

    public void b(int v, int v1) {
    }

    public void b(Bitmap bitmap0) {
    }

    private void c(Bitmap bitmap0) {
    }

    private void c(boolean z) {

        class com.amap.api.mapcore.util.da.1 implements AnimationListener {
            final boolean a;
            final da b;

            com.amap.api.mapcore.util.da.1(da da0, boolean z) {
            }

            @Override  // com.amap.api.maps.model.animation.Animation$AnimationListener
            public void onAnimationEnd() {
            }

            @Override  // com.amap.api.maps.model.animation.Animation$AnimationListener
            public void onAnimationStart() {
            }
        }

    }

    public int c() {
    }

    public void c(int v, int v1) throws RemoteException {
        if(this.J) {
            this.l = v;
            this.m = v1;
            return;
        }
        this.j = v;
        this.k = v1;
        this.l = v;
        this.m = v1;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean calMapFPoint() throws RemoteException {
        return false;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean checkInBounds() {
    }

    private void d(Bitmap bitmap0) {
    }

    public void d() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public void draw(MapConfig mapConfig0) throws RemoteException {
    }

    private void e(Bitmap bitmap0) {
        synchronized(this) {
            if(bitmap0 != null && !bitmap0.isRecycled()) {
                this.c(this.D);
                this.D = bitmap0;
            }
        }
    }

    protected void e() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    private void f(Bitmap bitmap0) {
    }

    public boolean f() {
    }

    private boolean g(Bitmap bitmap0) {
    }

    protected void g() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() {
    }

    private Bitmap h() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void hideInfoWindow() {
    }

    private Bitmap i() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean isDrawFinish() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public boolean isInfoWindowShown() {
        return false;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() {
    }

    private void j() {
    }

    private int k() {
    }

    private void l() {
    }

    private void m() {
    }

    private void n() {
    }

    private void o() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public boolean onInfoWindowTap(MotionEvent motionEvent0) {
        return (this.q) && this.h != null && (this.F) && (eq.a(this.x, ((int)motionEvent0.getX()), ((int)motionEvent0.getY())));
    }

    private Rect p() {
    }

    private Rect q() {
    }

    private int r() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void redrawInfoWindow() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    private int s() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void setInfoWindowAdapterManager(ar ar0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowAnimation(Animation animation0, AnimationListener animation$AnimationListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowAppearAnimation(Animation animation0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowBackColor(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowBackEnable(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowBackScale(float f, float f1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowDisappearAnimation(Animation animation0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowMovingAnimation(Animation animation0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public void showInfoWindow(BaseOverlayImp baseOverlayImp0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void startAnimation() {
    }
}

