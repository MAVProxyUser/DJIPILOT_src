package com.amap.api.mapcore.util;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds.Builder;
import com.amap.api.maps.model.PolylineOptions.LineCapType;
import com.amap.api.maps.model.PolylineOptions.LineJoinType;
import com.amap.api.maps.model.PolylineOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate;
import com.autonavi.base.amap.mapcore.AMapNativePolyline;
import com.autonavi.base.amap.mapcore.AMapNativeRenderer;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.FPointBounds;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class cz implements IPolylineDelegate {
    private boolean A;
    private int B;
    private int C;
    private float D;
    private int E;
    private int F;
    private int G;
    private float H;
    private float I;
    private float J;
    private float K;
    private float L;
    private float M;
    private float N;
    private float O;
    private float P;
    private float[] Q;
    private int[] R;
    private int[] S;
    private boolean T;
    private FPointBounds U;
    private PolylineOptions V;
    private int W;
    private LineJoinType X;
    private LineCapType Y;
    private de Z;
    Rect a;
    private long aa;
    private boolean ab;
    private float ac;
    private float ad;
    private float ae;
    private int af;
    private List ag;
    private boolean ah;
    int b;
    ArrayList c;
    long d;
    private r e;
    private String f;
    private List g;
    private List h;
    private List i;
    private List j;
    private List k;
    private List l;
    private List m;
    private List n;
    private List o;
    private FloatBuffer p;
    private BitmapDescriptor q;
    private Object r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public cz(r r0, PolylineOptions polylineOptions0) {
    }

    private double a(double f, double f1, double f2, double f3, double f4, double f5) {
    }

    private double a(FPoint fPoint0, FPoint fPoint1, FPoint fPoint2) {
    }

    private x a(boolean z, BitmapDescriptor bitmapDescriptor0, boolean z1) {
    }

    private FPoint a(LatLng latLng0) {
    }

    private void a() {
    }

    private void a(float f, MapConfig mapConfig0) {
        int[] arr_v;
        List list2;
        List list1;
        Object object1;
        List list0;
        if(this.ah) {
            return;
        }
        int v = 0;
        if(!this.w) {
            try {
                if(this.j != null) {
                    this.S = new int[this.j.size()];
                    boolean z = Build.VERSION.SDK_INT >= 12;
                    this.b();
                    Iterator iterator0 = this.j.iterator();
                    int v2 = 0;
                    for(int v1 = 0; iterator0.hasNext(); ++v1) {
                        Object object0 = iterator0.next();
                        x x0 = this.a(z, ((BitmapDescriptor)object0), false);
                        if(x0 != null) {
                            v2 = x0.k();
                            this.D = x0.l();
                        }
                        this.S[v1] = v2;
                    }
                    this.w = true;
                }
                goto label_26;
            }
            catch(Throwable throwable0) {
            }
            hd.c(throwable0, "MarkerDelegateImp", "loadtexture");
            return;
        }
    label_26:
        FPoint[] arr_fPoint = mapConfig0.getGeoRectangle().getClipMapRect();
        try {
            list0 = this.h;
            if(this.a(arr_fPoint)) {
                object1 = this.r;
                __monitor_enter(object1);
                goto label_31;
            }
            else {
                goto label_37;
            }
            goto label_38;
        }
        catch(Throwable throwable1) {
            goto label_69;
        }
        try {
        label_31:
            list1 = eq.b(arr_fPoint, this.h, false);
            __monitor_exit(object1);
            goto label_38;
        label_35:
            __monitor_exit(object1);
        }
        catch(Throwable throwable2) {
            goto label_35;
        }
        try {
            throw throwable2;
        label_37:
            list1 = list0;
        label_38:
            if(list1.size() >= 2) {
                this.c(list1);
                list2 = this.n;
                __monitor_enter(list2);
                goto label_42;
            }
            return;
        }
        catch(Throwable throwable1) {
            goto label_69;
        }
        try {
        label_42:
            arr_v = new int[this.n.size()];
            for(int v3 = 0; v3 < arr_v.length; ++v3) {
                int v4 = (int)(((Integer)this.n.get(v3)));
                if(v4 < 0) {
                    v4 = 0;
                }
                arr_v[v3] = this.S[v4];
            }
            __monitor_exit(list2);
            goto label_56;
        label_54:
            __monitor_exit(list2);
        }
        catch(Throwable throwable3) {
            goto label_54;
        }
        try {
            throw throwable3;
        label_56:
            if(this.R != null) {
                v = 1;
            }
            if((1 & v) != 0) {
                float[] arr_f = this.Q;
                int v5 = this.b;
                float f1 = this.D;
                int[] arr_v1 = this.R;
                int v6 = this.R.length;
                float f2 = 1.0f - this.O;
                float[] arr_f1 = this.e.h();
                AMapNativeRenderer.nativeDrawLineByMultiTextureID(arr_f, v5, f, arr_v, f1, arr_v.length, arr_v1, v6, f2, arr_f1, this.Y.getTypeValue(), this.X.getTypeValue());
                return;
            }
            return;
        }
        catch(Throwable throwable1) {
        }
    label_69:
        throwable1.printStackTrace();
    }

    private void a(x x0) {
        if(x0 != null) {
            this.k.add(x0);
            x0.m();
        }
    }

    private void a(MapConfig mapConfig0) {
    }

    private boolean a(FPoint fPoint0, FPoint fPoint1) {
    }

    private boolean a(FPoint[] arr_fPoint) {
    }

    IPoint a(IPoint iPoint0, IPoint iPoint1, IPoint iPoint2, double f, int v) {
    }

    public void a(int v) {
    }

    public void a(de de0) {
    }

    void a(LatLng latLng0, LatLng latLng1, List list0, Builder latLngBounds$Builder0) {
    }

    public void a(LineCapType polylineOptions$LineCapType0) {
        this.Y = polylineOptions$LineCapType0;
    }

    public void a(LineJoinType polylineOptions$LineJoinType0) {
    }

    void a(List list0) throws RemoteException {
    }

    void a(List list0, List list1, double f) {
    }

    public void a(boolean z) {
    }

    private void b() {
    }

    private void b(float f, MapConfig mapConfig0) {
    }

    public boolean b(List list0) {
    }

    private int c() {
    }

    private void c(float f, MapConfig mapConfig0) {
    }

    private void c(List list0) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean calMapFPoint() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean checkInBounds() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate
    public boolean contains(LatLng latLng0) {
    }

    private ArrayList d() {
    }

    private void d(float f, MapConfig mapConfig0) {
    }

    private void d(List list0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        List list1;
        List list0;
        try {
            this.remove();
            if(this.k != null && this.k.size() > 0) {
                for(int v = 0; v < this.k.size(); ++v) {
                    x x0 = (x)this.k.get(v);
                    if(x0 != null) {
                        this.e.a(x0);
                        this.e.g().removeTextureItem(x0.p());
                    }
                }
                this.k.clear();
            }
            if(this.Q != null) {
                this.Q = null;
            }
            if(this.p != null) {
                this.p.clear();
                this.p = null;
            }
            if(this.j != null && this.j.size() > 0) {
                for(Object object0: this.j) {
                    ((BitmapDescriptor)object0).recycle();
                }
            }
            __monitor_enter(this);
        }
        catch(Throwable throwable0) {
            goto label_57;
        }
        try {
            if(this.q != null) {
                this.q.recycle();
            }
            __monitor_exit(this);
            goto label_30;
        label_28:
            __monitor_exit(this);
        }
        catch(Throwable throwable1) {
            goto label_28;
        }
        try {
            throw throwable1;
        label_30:
            list0 = this.m;
            __monitor_enter(list0);
        }
        catch(Throwable throwable0) {
            goto label_57;
        }
        try {
            if(this.m != null) {
                this.m.clear();
            }
            __monitor_exit(list0);
            goto label_39;
        label_37:
            __monitor_exit(list0);
        }
        catch(Throwable throwable2) {
            goto label_37;
        }
        try {
            throw throwable2;
        label_39:
            if(this.l != null) {
                list1 = this.l;
                __monitor_enter(list1);
                goto label_42;
            }
            goto label_49;
        }
        catch(Throwable throwable0) {
            goto label_57;
        }
        try {
        label_42:
            this.l.clear();
            this.l = null;
            __monitor_exit(list1);
            goto label_49;
        label_47:
            __monitor_exit(list1);
        }
        catch(Throwable throwable3) {
            goto label_47;
        }
        try {
            throw throwable3;
        label_49:
            if(this.i != null) {
                this.i.clear();
                this.i = null;
            }
            this.V = null;
            if(this.aa != 0L) {
                AMapNativePolyline.nativeDestroy(this.aa);
                return;
            }
            return;
        }
        catch(Throwable throwable0) {
        }
    label_57:
        hd.c(throwable0, "PolylineDelegateImp", "destroy");
        throwable0.printStackTrace();
        Log.d("destroy erro", "PolylineDelegateImp destroy");
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public void draw(MapConfig mapConfig0) throws RemoteException {
    }

    private List e(List list0) {
    }

    private void e(float f, MapConfig mapConfig0) {
        Object object0;
        FPoint[] arr_fPoint;
        List list0;
        int v;
        if(!this.w) {
            __monitor_enter(this);
            try {
                if(this.q != null) {
                    x x0 = this.a(Build.VERSION.SDK_INT >= 12, this.q, true);
                    if(x0 == null) {
                        v = 0;
                    }
                    else {
                        v = x0.k();
                        this.D = x0.l();
                    }
                    this.C = v;
                    this.w = true;
                }
                goto label_16;
            }
            catch(Throwable throwable0) {
                try {
                    hd.c(throwable0, "MarkerDelegateImp", "loadtexture");
                    __monitor_exit(this);
                    return;
                label_16:
                    __monitor_exit(this);
                    goto label_21;
                label_19:
                    __monitor_exit(this);
                }
                catch(Throwable throwable1) {
                    goto label_19;
                }
            }
            throw throwable1;
        }
        try {
        label_21:
            list0 = this.h;
            if(this.e.g() == null) {
                return;
            }
            if(mapConfig0.getChangeRatio() == 1.0 && this.Q != null) {
                ++this.W;
                if(this.W > 2) {
                    AMapNativeRenderer.nativeDrawLineByTextureID(this.Q, this.b, f, this.e.g().getDottedLineTextureID(this.G), this.e.g().getLineTextureRatio(), this.L, this.M, this.N, this.K, 0.0f, true, true, false, this.e.h(), this.Y.getTypeValue(), this.X.getTypeValue());
                    return;
                }
            }
            this.W = 0;
            arr_fPoint = mapConfig0.getGeoRectangle().getClipMapRect();
            if(this.a(arr_fPoint)) {
                object0 = this.r;
                __monitor_enter(object0);
                goto label_34;
            }
            goto label_40;
        }
        catch(Throwable unused_ex) {
            return;
        }
        try {
        label_34:
            list0 = eq.a(arr_fPoint, this.h, false);
            __monitor_exit(object0);
            goto label_40;
        label_38:
            __monitor_exit(object0);
        }
        catch(Throwable throwable2) {
            goto label_38;
        }
        try {
            return;
        label_40:
            if(list0.size() >= 2) {
                this.c(list0);
                AMapNativeRenderer.nativeDrawLineByTextureID(this.Q, this.b, f, this.e.g().getDottedLineTextureID(this.G), this.e.g().getLineTextureRatio(), this.L, this.M, this.N, this.K, 0.0f, true, true, false, this.e.h(), this.Y.getTypeValue(), this.X.getTypeValue());
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    private void f(float f, MapConfig mapConfig0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public int getColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public LatLng getNearestLatLng(LatLng latLng0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public PolylineOptions getOptions() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public List getPoints() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public float getShownRatio() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public float getWidth() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.I;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public boolean isDottedLine() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean isDrawFinish() {
        return this.z;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public boolean isGeodesic() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.s;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate
    public void reLoadTexture() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setColor(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate
    public void setColorValues(List list0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setCustemTextureIndex(List list0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setCustomTexture(BitmapDescriptor bitmapDescriptor0) {
        long v = System.nanoTime();
        if(v - this.d < 16L) {
            return;
        }
        this.d = v;
        if(bitmapDescriptor0 == null) {
            return;
        }
        synchronized(this) {
            if(bitmapDescriptor0.equals(this.q)) {
                return;
            }
            this.t = false;
            this.w = false;
            this.B = 1;
            this.q = bitmapDescriptor0;
            this.e.g().setRunLowFrame(false);
            if(this.V != null) {
                this.V.setCustomTexture(bitmapDescriptor0);
            }
            return;
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate
    public void setCustomTextureList(List list0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setDottedLine(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setGeodesic(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setOptions(PolylineOptions polylineOptions0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setPoints(List list0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setShowRange(float f, float f1) {
        double f6;
        int v5;
        float f2 = f;
        float f3 = f1;
        this.ad = f2;
        this.ae = f3;
        Object object0 = this.r;
        synchronized(object0) {
            int v = this.g.size();
            if(v < 2) {
                return;
            }
            if((f2 > f3)) {
                this.ag.clear();
                Log.d("mapcore", "setShownRange return begin < end");
                return;
            }
            if(f2 < 0.0f || (Float.isNaN(f))) {
                f2 = 0.0f;
            }
            else if((f2 >= ((float)v))) {
                f2 = (float)(v - 1);
            }
            if((f3 < 0.0f)) {
                f3 = 0.0f;
            }
            else if(((f3 >= ((float)v))) || (Float.isNaN(f1))) {
                f3 = (float)(v - 1);
            }
            if(this.u) {
                int v1 = this.i.size();
                if(v1 < 2) {
                    Log.d("mapcore", "setShownRatio return m_polylineOptions.m_latLngPoints.size() < MIN_POLYLINE_COUNT");
                    return;
                }
                f2 = f2 / ((float)(v1 - 1)) * ((float)(v - 1));
                f3 = f3 / ((float)(v1 - 1)) * ((float)(v - 1));
            }
            this.ag.clear();
            int v2 = (int)Math.floor(f2);
            int v3 = (int)Math.floor(f3);
            double f4 = (double)(f2 - ((float)v2));
            double f5 = (double)(f3 - ((float)v3));
            IPoint iPoint0 = null;
            IPoint iPoint1 = null;
            int v4 = v2;
            while(v4 < v) {
                IPoint iPoint2 = (IPoint)this.g.get(v4);
                if(v2 >= v4) {
                    v5 = v;
                    f6 = f5;
                    iPoint0 = iPoint2;
                    iPoint1 = iPoint0;
                }
                else {
                    if(v2 < v4 && v2 == v4 - 1) {
                        IPoint iPoint3 = new IPoint();
                        v5 = v;
                        f6 = f5;
                        iPoint3.x = (int)(((double)iPoint0.x) + ((double)(iPoint2.x - iPoint0.x)) * f4);
                        iPoint3.y = (int)(((double)iPoint0.y) + ((double)(iPoint2.y - iPoint0.y)) * f4);
                        this.ag.add(iPoint3);
                        if(v3 == v2) {
                            IPoint iPoint4 = new IPoint();
                            iPoint4.x = (int)(((double)iPoint0.x) + ((double)(iPoint2.x - iPoint0.x)) * f6);
                            iPoint4.y = (int)(((double)iPoint0.y) + ((double)(iPoint2.y - iPoint0.y)) * f6);
                            this.ag.add(iPoint4);
                            break;
                        }
                        this.ag.add(iPoint2);
                        iPoint1 = iPoint2;
                        goto label_76;
                    }
                    v5 = v;
                    f6 = f5;
                    if(v2 < v4 && v3 >= v4) {
                        this.ag.add(iPoint2);
                        iPoint1 = iPoint2;
                        goto label_76;
                    }
                    if(v3 < v4) {
                        IPoint iPoint5 = new IPoint();
                        iPoint5.x = (int)(((double)iPoint1.x) + ((double)(iPoint2.x - iPoint1.x)) * f6);
                        iPoint5.y = (int)(((double)iPoint1.y) + ((double)(iPoint2.y - iPoint1.y)) * f6);
                        this.ag.add(iPoint5);
                        break;
                    }
                }
            label_76:
                ++v4;
                v = v5;
                f5 = f6;
            }
            if(v2 >= 0) {
                this.af = v2;
            }
        }
        this.x = true;
        this.e.g().setRunLowFrame(false);
        this.V.setShownRange(this.ad, this.ae);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setShownRatio(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setTransparency(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.s = z;
        this.e.g().setRunLowFrame(false);
        PolylineOptions polylineOptions0 = this.V;
        if(polylineOptions0 != null) {
            polylineOptions0.visible(z);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setWidth(float f) throws RemoteException {
        this.H = f;
        this.e.g().setRunLowFrame(false);
        this.V.width(f);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate
    public void useGradient(boolean z) {
    }
}

