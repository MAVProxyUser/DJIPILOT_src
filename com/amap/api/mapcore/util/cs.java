package com.amap.api.mapcore.util;

import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IGroundOverlayDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.nio.FloatBuffer;
import java.util.List;

public class cs implements IGroundOverlayDelegate {
    float[] a;
    c b;
    private IAMapDelegate c;
    private BitmapDescriptor d;
    private LatLng e;
    private float f;
    private float g;
    private LatLngBounds h;
    private float i;
    private float j;
    private boolean k;
    private float l;
    private float m;
    private float n;
    private float o;
    private String p;
    private FloatBuffer q;
    private FloatBuffer r;
    private int s;
    private boolean t;
    private boolean u;
    private List v;
    private r w;

    private cs(IAMapDelegate iAMapDelegate0) {
    }

    public cs(IAMapDelegate iAMapDelegate0, r r0) {
    }

    private int a(boolean z, BitmapDescriptor bitmapDescriptor0) {
    }

    private void a() {
        LatLng latLng0 = this.e;
        if(latLng0 == null) {
            return;
        }
        double f = ((double)this.f) / (Math.cos(latLng0.latitude * 0.017453) * 6371000.79 * 0.017453);
        double f1 = ((double)this.g) / 111194.940433;
        try {
            this.h = new LatLngBounds(new LatLng(this.e.latitude - ((double)(1.0f - this.o)) * f1, this.e.longitude - ((double)this.n) * f), new LatLng(this.e.latitude + ((double)this.o) * f1, this.e.longitude + ((double)(1.0f - this.n)) * f));
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        this.c();
    }

    private void a(int v, FloatBuffer floatBuffer0, FloatBuffer floatBuffer1) {
    }

    private void a(x x0) {
        if(x0 != null) {
            this.v.add(x0);
            x0.m();
        }
    }

    private void a(DPoint dPoint0, double f, double f1, double f2, double f3, IPoint iPoint0) {
        double f4 = f - f2 * ((double)this.n);
        double f5 = f3 * ((double)(1.0f - this.o)) - f1;
        double f6 = ((double)(-this.i)) * 0.017453;
        iPoint0.x = (int)(dPoint0.x + (Math.cos(f6) * f4 + Math.sin(f6) * f5));
        iPoint0.y = (int)(dPoint0.y + (f5 * Math.cos(f6) - f4 * Math.sin(f6)));
    }

    private void b() {
    }

    private void c() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean calMapFPoint() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean checkInBounds() {
    }

    private void d() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public void draw(MapConfig mapConfig0) throws RemoteException {
    }

    private void e() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    private int f() {
    }

    private void g() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getBearing() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public LatLngBounds getBounds() throws RemoteException {
        return this.h;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getHeight() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if(this.p == null) {
            this.p = this.c.createId("GroundOverlay");
        }
        return this.p;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public LatLng getPosition() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getTransparency() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getWidth() throws RemoteException {
        return this.f;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.j;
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

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IGroundOverlayDelegate
    public void reLoadTexture() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IGroundOverlayDelegate
    public void setAnchor(float f, float f1) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setBearing(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setDimensions(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setDimensions(float f, float f1) throws RemoteException {
        if(((f <= 0.0f)) || ((f1 <= 0.0f))) {
            Log.w("GroundOverlayDelegateImp", "Width and Height must be non-negative");
        }
        if((this.t) && this.f != f && this.g != f1) {
            this.f = f;
            this.g = f1;
            this.a();
        }
        else {
            this.f = f;
            this.g = f1;
        }
        this.c.setRunLowFrame(false);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setImage(BitmapDescriptor bitmapDescriptor0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setPosition(LatLng latLng0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setPositionFromBounds(LatLngBounds latLngBounds0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setTransparency(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.k = z;
        this.c.setRunLowFrame(false);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
    }
}

