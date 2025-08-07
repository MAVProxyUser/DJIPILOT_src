package com.amap.api.mapcore.util;

import android.graphics.Rect;
import android.os.RemoteException;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.ae.gmap.gloverlay.GLOverlay.EAMapOverlayTpye;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.INavigateArrowDelegate;
import com.autonavi.base.amap.mapcore.AMapNativeRenderer;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.util.List;

public class cw implements INavigateArrowDelegate {
    private boolean A;
    int[] a;
    int[] b;
    float c;
    float d;
    float e;
    float f;
    Rect g;
    boolean h;
    float[] i;
    int j;
    private IAMapDelegate k;
    private float l;
    private int m;
    private int n;
    private float o;
    private boolean p;
    private String q;
    private List r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private Object x;
    private String y;
    private final int z;

    public cw(IAMapDelegate iAMapDelegate0) {
    }

    static IAMapDelegate a(cw cw0) {
    }

    static String a(cw cw0, String s) {
    }

    private List a() throws RemoteException {
    }

    void a(List list0) throws RemoteException {
    }

    public boolean a(MapConfig mapConfig0) throws RemoteException {
    }

    static String b(cw cw0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean calMapFPoint() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean checkInBounds() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public void draw(MapConfig mapConfig0) throws RemoteException {
        if(this.h) {
            return;
        }
        if(this.r != null && this.r.size() != 0 && this.l > 0.0f) {
            if(!this.u) {
                if(this.y != null && (this.v)) {
                    this.k.getGLMapEngine().updateNativeArrowOverlay(1, this.y, this.a, this.b, this.m, this.n, this.z, this.l, 0x6F, 0xDE, 333, false);
                    this.A = false;
                }
                this.a(this.k.getMapConfig());
                if(this.i != null && this.s > 0) {
                    float f = this.k.getMapProjection().getMapLenWithWin(((int)this.l));
                    AMapNativeRenderer.nativeDrawLineByTextureID(this.i, this.j, f, this.k.getLineTextureID(), this.k.getLineTextureRatio(), this.d, this.e, this.f, this.c, 0.0f, false, true, true, this.k.getFinalMatrix(), 2, 0);
                    this.v = false;
                    this.w = false;
                }
            }
            else if(this.k != null && this.k.getGLMapEngine() != null) {
                if(this.y == null) {
                    this.y = this.k.getGLMapEngine().addNativeOverlay(1, EAMapOverlayTpye.AMAPOVERLAY_ARROW.ordinal(), this.hashCode());
                }
                if(this.y != null && (this.A)) {
                    this.k.getGLMapEngine().updateNativeArrowOverlay(1, this.y, this.a, this.b, this.m, this.n, this.z, this.l, 0x6F, 0xDE, 333, this.p);
                    this.v = true;
                    this.w = this.p;
                    this.A = false;
                }
            }
            this.t = true;
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public List getPoints() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public int getSideColor() throws RemoteException {
        return this.n;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public int getTopColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public float getWidth() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.o;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public boolean is3DModel() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean isDrawFinish() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        if(this.h) {
            return;
        }
        if(this.k != null && this.k.getGLMapEngine() != null && this.y != null) {
            this.k.queueEvent(new Runnable() {
                final cw a;

                @Override
                public void run() {
                }
            });
        }
        this.k.removeGLOverlay(this.getId());
        this.k.setRunLowFrame(false);
        this.h = true;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void set3DModel(boolean z) {
        this.u = z;
        this.w = this.p;
        this.A = true;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setPoints(List list0) throws RemoteException {
        this.a(list0);
        this.A = true;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setSideColor(int v) throws RemoteException {
        this.n = v;
        this.k.setRunLowFrame(false);
        this.A = true;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setTopColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setWidth(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
    }
}

