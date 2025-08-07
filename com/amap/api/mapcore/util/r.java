package com.amap.api.mapcore.util;

import android.os.Handler;
import android.os.RemoteException;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.GroundOverlayOptions;
import com.amap.api.maps.model.HeatMapLayerOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.autonavi.amap.api.mapcore.overlays.IBuildingDelegate;
import com.autonavi.amap.api.mapcore.overlays.IParticleLatyer;
import com.autonavi.amap.mapcore.interfaces.IHeatMapLayer;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IArcDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.ICircleDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IGroundOverlayDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.INavigateArrowDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IPolylineDelegate;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class r implements IGlOverlayLayer {
    static class a implements Serializable, Comparator {
        @Override
        public int compare(Object object0, Object object1) {
            IOverlayDelegate iOverlayDelegate0 = (IOverlayDelegate)object0;
            IOverlayDelegate iOverlayDelegate1 = (IOverlayDelegate)object1;
            if(iOverlayDelegate0 != null && iOverlayDelegate1 != null) {
                try {
                    if((iOverlayDelegate0.getZIndex() > iOverlayDelegate1.getZIndex())) {
                        return 1;
                    }
                    return iOverlayDelegate0.getZIndex() < iOverlayDelegate1.getZIndex() ? -1 : 0;
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "GlOverlayLayer", "compare");
                    throwable0.printStackTrace();
                    return 0;
                }
            }
            return 0;
        }
    }

    IAMapDelegate a;
    a b;
    private de c;
    private int d;
    private List e;
    private List f;
    private int[] g;
    private volatile boolean h;
    private Handler i;
    private Runnable j;

    public r(IAMapDelegate iAMapDelegate0) {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public boolean IsCircleContainPoint(CircleOptions circleOptions0, LatLng latLng0) {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public boolean IsPolygonContainsPoint(PolygonOptions polygonOptions0, LatLng latLng0) {
    }

    static List a(r r0) {
    }

    private void a(IOverlayDelegate iOverlayDelegate0) throws RemoteException {
    }

    public x a(BitmapDescriptor bitmapDescriptor0) {
        return this.a == null ? null : this.a.getTextureItem(bitmapDescriptor0, true);
    }

    public IBuildingDelegate a() throws RemoteException {
    }

    public IParticleLatyer a(ParticleOverlayOptions particleOverlayOptions0) throws RemoteException {
    }

    public IHeatMapLayer a(HeatMapLayerOptions heatMapLayerOptions0) throws RemoteException {
    }

    public IArcDelegate a(ArcOptions arcOptions0) throws RemoteException {
    }

    public ICircleDelegate a(CircleOptions circleOptions0) throws RemoteException {
        ICircleDelegate iCircleDelegate0;
        synchronized(this) {
            if(circleOptions0 == null) {
                return null;
            }
            goto label_4;
        }
        return null;
        try {
        label_4:
            iCircleDelegate0 = new cq(this.a);
            ((cq)iCircleDelegate0).setFillColor(circleOptions0.getFillColor());
            ((cq)iCircleDelegate0).setCenter(circleOptions0.getCenter());
            ((cq)iCircleDelegate0).setVisible(circleOptions0.isVisible());
            ((cq)iCircleDelegate0).setHoleOptions(circleOptions0.getHoleOptions());
            ((cq)iCircleDelegate0).setStrokeWidth(circleOptions0.getStrokeWidth());
            ((cq)iCircleDelegate0).setZIndex(circleOptions0.getZIndex());
            ((cq)iCircleDelegate0).setStrokeColor(circleOptions0.getStrokeColor());
            ((cq)iCircleDelegate0).setRadius(circleOptions0.getRadius());
            ((cq)iCircleDelegate0).setDottedLineType(circleOptions0.getStrokeDottedLineType());
            ((cq)iCircleDelegate0).a(circleOptions0.isUsePolylineStroke());
            this.a(iCircleDelegate0);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return iCircleDelegate0;
    }

    public IGroundOverlayDelegate a(GroundOverlayOptions groundOverlayOptions0) throws RemoteException {
    }

    public INavigateArrowDelegate a(NavigateArrowOptions navigateArrowOptions0) throws RemoteException {
    }

    public IOverlayDelegate a(LatLng latLng0) {
        IOverlayDelegate iOverlayDelegate0;
        synchronized(this) {
            Iterator iterator0 = this.e.iterator();
            while(true) {
            label_2:
                if(!iterator0.hasNext()) {
                    return null;
                }
                Object object0 = iterator0.next();
                iOverlayDelegate0 = (IOverlayDelegate)object0;
                if(iOverlayDelegate0 == null || !iOverlayDelegate0.isDrawFinish() || !(iOverlayDelegate0 instanceof IPolylineDelegate) || !((IPolylineDelegate)iOverlayDelegate0).contains(latLng0)) {
                    goto label_2;
                }
                return iOverlayDelegate0;
            }
        }
        return iOverlayDelegate0;
    }

    public IPolygonDelegate a(PolygonOptions polygonOptions0) throws RemoteException {
    }

    public IPolylineDelegate a(PolylineOptions polylineOptions0) throws RemoteException {
    }

    public String a(String s) {
    }

    public void a(de de0) {
    }

    public void a(x x0) {
    }

    public void a(boolean z) {
    }

    public void a(boolean z, int v) {
    }

    public boolean a(String s, boolean z) throws RemoteException {
        boolean z1;
        synchronized(this) {
            IOverlayDelegate iOverlayDelegate0 = this.c(s);
            if(iOverlayDelegate0 != null) {
                if(z) {
                    iOverlayDelegate0.destroy();
                }
                z1 = this.e.remove(iOverlayDelegate0);
                return z1;
            }
            return false;
        }
        return z1;
    }

    public de b() {
    }

    public void b(String s) {
    }

    IOverlayDelegate c(String s) throws RemoteException {
    }

    public void c() {
        __monitor_enter(this);
        this.d = 0;
        __monitor_exit(this);
    }

    public void d() {
        __monitor_enter(this);
        try {
            for(Object object0: this.e) {
                ((IOverlayDelegate)object0).destroy();
            }
            this.b(null);
        }
        catch(Throwable throwable0) {
            try {
                hd.c(throwable0, "GlOverlayLayer", "destory");
                throwable0.printStackTrace();
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        }
        __monitor_exit(this);
    }

    public void e() {
    }

    public void f() {
    }

    public IAMapDelegate g() {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public int getCurrentParticleNum(String s) {
        return 0;
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public LatLng getNearestLatLng(PolylineOptions polylineOptions0, LatLng latLng0) {
    }

    public float[] h() {
        return this.a == null ? new float[16] : this.a.getFinalMatrix();
    }

    private void i() {
        for(Object object0: this.e) {
            IOverlayDelegate iOverlayDelegate0 = (IOverlayDelegate)object0;
            if(iOverlayDelegate0 == null || !(iOverlayDelegate0 instanceof cp) && !(iOverlayDelegate0 instanceof ct)) {
                continue;
            }
            iOverlayDelegate0.destroy();
        }
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public void prepareIcon(Object object0) {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public void processCircleHoleOption(CircleOptions circleOptions0) {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public void processPolygonHoleOption(PolygonOptions polygonOptions0) {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public boolean removeOverlay(String s) throws RemoteException {
    }

    @Override  // com.amap.api.maps.interfaces.IGlOverlayLayer
    public void updateOption(String s, Object object0) {
    }

    class com.amap.api.mapcore.util.r.1 implements Runnable {
        final r a;

        com.amap.api.mapcore.util.r.1(r r0) {
        }

        @Override
        public void run() {
        }
    }

}

