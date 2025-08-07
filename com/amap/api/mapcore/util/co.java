package com.amap.api.mapcore.util;

import android.os.RemoteException;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IArcDelegate;
import com.autonavi.base.amap.mapcore.AMapNativeRenderer;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;

public class co implements IArcDelegate {
    float a;
    float b;
    float c;
    float d;
    private LatLng e;
    private LatLng f;
    private LatLng g;
    private float h;
    private int i;
    private float j;
    private boolean k;
    private String l;
    private IAMapDelegate m;
    private float[] n;
    private int o;
    private boolean p;
    private double q;
    private double r;
    private double s;
    private double t;
    private double u;

    public co(IAMapDelegate iAMapDelegate0) {
    }

    private double a(double f, double f1, double f2, double f3) {
    }

    private FPoint a(GLMapState gLMapState0, double f, double f1, double f2) {
        int v = (int)(f1 + Math.cos(f) * this.q);
        int v1 = (int)(f2 + -Math.sin(f) * this.q);
        FPoint fPoint0 = FPoint.obtain();
        MapConfig mapConfig0 = this.m.getMapConfig();
        if(mapConfig0 != null) {
            fPoint0.x = (float)(v - ((int)mapConfig0.getSX()));
            fPoint0.y = (float)(v1 - ((int)mapConfig0.getSY()));
        }
        return fPoint0;
    }

    private boolean a() {
    }

    private void b() {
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
        if(this.e != null && this.f != null && this.g != null && (this.k)) {
            this.calMapFPoint();
            if(this.n != null && this.o > 0) {
                float f = this.m.getMapProjection().getMapLenWithWin(((int)this.h));
                this.m.getMapProjection().getMapLenWithWin(1);
                float[] arr_f = this.n;
                int v = this.m.getLineTextureID();
                float f1 = this.m.getLineTextureRatio();
                float f2 = this.b;
                float f3 = this.c;
                float f4 = this.d;
                float f5 = this.a;
                float[] arr_f1 = this.m.getFinalMatrix();
                AMapNativeRenderer.nativeDrawLineByTextureID(arr_f, arr_f.length, f, v, f1, f2, f3, f4, f5, 0.0f, false, true, false, arr_f1, 3, 0);
            }
            this.p = true;
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if(this.l == null) {
            this.l = this.m.createId("Arc");
        }
        return this.l;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IArc
    public int getStrokeColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IArc
    public float getStrokeWidth() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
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
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IArcDelegate
    public void setEnd(LatLng latLng0) {
        this.g = latLng0;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IArcDelegate
    public void setPassed(LatLng latLng0) {
        this.f = latLng0;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IArcDelegate
    public void setStart(LatLng latLng0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IArc
    public void setStrokeColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IArc
    public void setStrokeWidth(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
    }
}

