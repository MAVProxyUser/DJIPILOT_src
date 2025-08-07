package com.amap.api.mapcore.util;

import android.os.RemoteException;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.ICircleDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.nio.FloatBuffer;
import java.util.List;

public class cq implements ICircleDelegate {
    private static int A;
    private static int B;
    private static double C;
    float a;
    private LatLng b;
    private double c;
    private float d;
    private int e;
    private int f;
    private float g;
    private boolean h;
    private String i;
    private IAMapDelegate j;
    private FloatBuffer k;
    private int l;
    private boolean m;
    private IPoint n;
    private FPoint o;
    private List p;
    private List q;
    private int r;
    private int s;
    private FloatBuffer t;
    private FloatBuffer u;
    private static Object v;
    private int w;
    private boolean x;
    private e y;
    private static float z;

    static {
    }

    public cq(IAMapDelegate iAMapDelegate0) {
        this.b = null;
        this.c = 0.0;
        this.d = 10.0f;
        this.e = 0xFF000000;
        this.f = 0;
        this.g = 0.0f;
        this.h = true;
        this.l = 0;
        this.m = false;
        this.n = IPoint.obtain();
        this.o = FPoint.obtain();
        this.w = -1;
        this.a = 0.0f;
        this.x = false;
        this.j = iAMapDelegate0;
        try {
            this.i = this.getId();
        }
        catch(RemoteException remoteException0) {
            hd.c(remoteException0, "CircleDelegateImp", "create");
            remoteException0.printStackTrace();
        }
    }

    private float a(double f) {
    }

    private List a(List list0) throws RemoteException {
    }

    private void a(List list0, int v, int v1) throws RemoteException {
    }

    private boolean a(PolygonHoleOptions polygonHoleOptions0) {
    }

    static IPoint[] a(IPoint[] arr_iPoint) {
    }

    void a() {
    }

    public void a(CircleHoleOptions circleHoleOptions0) throws RemoteException {
        if(circleHoleOptions0.getCenter() != null) {
            IPoint iPoint0 = IPoint.obtain();
            FPoint fPoint0 = FPoint.obtain();
            GLMapState.lonlat2Geo(circleHoleOptions0.getCenter().longitude, circleHoleOptions0.getCenter().latitude, iPoint0);
            float[] arr_f = new float[1086];
            double f = this.b(circleHoleOptions0.getCenter().latitude) * circleHoleOptions0.getRadius();
            fPoint0.x = (float)(iPoint0.x - ((int)this.j.getMapConfig().getSX()));
            fPoint0.y = (float)(iPoint0.y - ((int)this.j.getMapConfig().getSY()));
            arr_f[0] = fPoint0.x;
            arr_f[1] = fPoint0.y;
            arr_f[2] = 0.0f;
            int v = 0;
            while(v < 361) {
                double f1 = ((double)v) * 3.141593 / 180.0;
                int v1 = (int)(((double)iPoint0.y) + Math.cos(f1) * f);
                fPoint0.x = (float)(((int)(((double)iPoint0.x) + Math.sin(f1) * f)) - ((int)this.j.getMapConfig().getSX()));
                fPoint0.y = (float)(v1 - ((int)this.j.getMapConfig().getSY()));
                ++v;
                arr_f[v * 3] = fPoint0.x;
                arr_f[v * 3 + 1] = fPoint0.y;
                arr_f[v * 3 + 2] = 0.0f;
            }
            this.r = 362;
            this.t = eq.a(arr_f);
            iPoint0.recycle();
            fPoint0.recycle();
        }
    }

    public void a(boolean z) {
    }

    private double b(double f) {
    }

    private void b() {
    }

    private boolean b(CircleHoleOptions circleHoleOptions0) {
    }

    private void c() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean calMapFPoint() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean checkInBounds() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public boolean contains(LatLng latLng0) throws RemoteException {
    }

    private void d() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public void draw(MapConfig mapConfig0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public LatLng getCenter() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public int getDottedLineType() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public int getFillColor() throws RemoteException {
        return this.f;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public List getHoleOptions() throws RemoteException {
        return this.p;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public double getRadius() throws RemoteException {
        return this.c;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public int getStrokeColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public float getStrokeWidth() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return 0;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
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

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setCenter(LatLng latLng0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setDottedLineType(int v) {
        this.w = v;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setFillColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setHoleOptions(List list0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setRadius(double f) throws RemoteException {
        this.c = f;
        this.a();
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setStrokeColor(int v) throws RemoteException {
        this.e = v;
        this.j.setRunLowFrame(false);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setStrokeWidth(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
    }
}

