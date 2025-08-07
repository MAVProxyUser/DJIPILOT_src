package com.amap.api.mapcore.util;

import android.graphics.Rect;
import android.os.RemoteException;
import com.amap.api.maps.model.AMapPara.LineCapType;
import com.amap.api.maps.model.AMapPara.LineJoinType;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import com.autonavi.base.amap.mapcore.Rectangle;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class cy implements IPolygonDelegate {
    private static float A;
    private static int B;
    private static int C;
    private int D;
    private int E;
    private FloatBuffer F;
    private FloatBuffer G;
    private static double H;
    Rect a;
    private IAMapDelegate b;
    private float c;
    private boolean d;
    private boolean e;
    private String f;
    private float g;
    private int h;
    private int i;
    private List j;
    private List k;
    private List l;
    private List m;
    private List n;
    private FloatBuffer o;
    private FloatBuffer p;
    private int q;
    private int r;
    private boolean s;
    private float t;
    private Object u;
    private boolean v;
    private LineJoinType w;
    private LineCapType x;
    private float y;
    private e z;

    static {
    }

    public cy(IAMapDelegate iAMapDelegate0) {
    }

    private float a(double f) {
    }

    private void a() {
    }

    private void a(List list0) throws RemoteException {
    }

    private void a(List list0, int v, int v1) throws RemoteException {
        if(list0.size() < 2) {
            return;
        }
        float[] arr_f = new float[list0.size() * 3];
        IPoint[] arr_iPoint = new IPoint[list0.size()];
        int v3 = 0;
        for(Object object0: list0) {
            arr_f[v3 * 3] = (float)(((IPoint)object0).x - v);
            arr_f[v3 * 3 + 1] = (float)(((IPoint)object0).y - v1);
            arr_f[v3 * 3 + 2] = 0.0f;
            arr_iPoint[v3] = (IPoint)object0;
            ++v3;
        }
        IPoint[] arr_iPoint1 = cy.a(arr_iPoint);
        if(arr_iPoint1.length == 0) {
            cy.H = cy.H == 10000000000.0 ? 100000000.0 : 10000000000.0;
            arr_iPoint1 = cy.a(arr_iPoint);
        }
        float[] arr_f1 = new float[arr_iPoint1.length * 3];
        int v4 = 0;
        for(int v2 = 0; v2 < arr_iPoint1.length; ++v2) {
            IPoint iPoint0 = arr_iPoint1[v2];
            arr_f1[v4 * 3] = (float)(iPoint0.x - v);
            arr_f1[v4 * 3 + 1] = (float)(iPoint0.y - v1);
            arr_f1[v4 * 3 + 2] = 0.0f;
            ++v4;
        }
        this.D = arr_iPoint.length;
        this.E = arr_iPoint1.length;
        this.F = eq.a(arr_f);
        this.G = eq.a(arr_f1);
    }

    private boolean a(PolygonHoleOptions polygonHoleOptions0) {
    }

    private boolean a(IPoint iPoint0, IPoint iPoint1) {
        return ((float)(iPoint1.x - iPoint0.x)) >= this.t || ((float)(iPoint1.x - iPoint0.x)) <= -this.t || ((float)(iPoint1.y - iPoint0.y)) >= this.t || ((float)(iPoint1.y - iPoint0.y)) <= -this.t;
    }

    private boolean a(Rectangle rectangle0) {
    }

    static IPoint[] a(IPoint[] arr_iPoint) {
    }

    public void a(LineJoinType aMapPara$LineJoinType0) {
    }

    public void a(CircleHoleOptions circleHoleOptions0) throws RemoteException {
    }

    public void a(boolean z) {
    }

    private double b(double f) {
    }

    private List b(List list0) throws RemoteException {
        List list1 = new ArrayList();
        if(list0 != null) {
            Object object0 = null;
            for(Object object1: list0) {
                LatLng latLng0 = (LatLng)object1;
                if(latLng0.equals(object0)) {
                    continue;
                }
                IPoint iPoint0 = IPoint.obtain();
                this.b.latlon2Geo(latLng0.latitude, latLng0.longitude, iPoint0);
                list1.add(iPoint0);
                eq.b(this.a, iPoint0.x, iPoint0.y);
                object0 = latLng0;
            }
            int v = list1.size();
            if(v > 1) {
                IPoint iPoint1 = (IPoint)list1.get(0);
                IPoint iPoint2 = (IPoint)list1.get(v - 1);
                if(iPoint1.x == iPoint2.x && iPoint1.y == iPoint2.y) {
                    list1.remove(v - 1);
                }
            }
        }
        if(eq.a(list1, 0, list1.size())) {
            Collections.reverse(list1);
        }
        return list1;
    }

    private void b() throws RemoteException {
    }

    private void b(List list0, int v, int v1) throws RemoteException {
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

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public boolean contains(LatLng latLng0) throws RemoteException {
    }

    private void d() {
        float f = this.b.getZoomLevel();
        if(this.l.size() > 5000) {
            if((f <= 12.0f)) {
                float f1 = this.g / 2.0f + f / 2.0f;
                this.t = this.b.getMapProjection().getMapLenWithWin(((int)(f1 <= 200.0f ? f1 : 200.0f)));
                return;
            }
            this.t = this.b.getMapProjection().getMapLenWithWin(10);
            return;
        }
        this.t = this.b.getMapProjection().getMapLenWithWin(2);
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

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public int getFillColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public List getHoleOptions() {
        return this.m;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate
    public List getHoles() {
        return this.j;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public List getPoints() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public int getStrokeColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public float getStrokeWidth() throws RemoteException {
        return this.g;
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
        return this.s;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate
    public boolean isGeodesic() {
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

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setFillColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate
    public void setGeodesic(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setHoleOptions(List list0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate
    public void setHoles(List list0) throws RemoteException {
        this.j = list0;
        this.b.setRunLowFrame(false);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setPoints(List list0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setStrokeColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setStrokeWidth(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.c = f;
        this.b.changeGLOverlayIndex();
        this.b.setRunLowFrame(false);
    }
}

