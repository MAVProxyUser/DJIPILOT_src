package com.amap.api.mapcore.util;

import android.os.RemoteException;
import com.amap.api.maps.model.HeatMapItem;
import com.amap.api.maps.model.HeatMapLayerOptions;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.interfaces.IHeatMapLayer;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate;
import com.autonavi.base.amap.mapcore.AMapNativeHeatMapLayer;
import com.autonavi.base.amap.mapcore.MapConfig;

public class ct implements IHeatMapLayer, IOverlayDelegate {
    long a;
    private r b;
    private boolean c;
    private String d;
    private float e;
    private boolean f;
    private de g;
    private HeatMapLayerOptions h;
    private boolean i;

    public ct(r r0) {
    }

    private boolean a() {
    }

    public void a(de de0) {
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
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IHeatMapLayer
    public HeatMapItem getHeatMapItem(LatLng latLng0) {
        if(latLng0 == null) {
            return null;
        }
        long v = this.a;
        if(v != -1L) {
            Object object0 = AMapNativeHeatMapLayer.nativeGetHeatMapItem(v, latLng0.latitude, latLng0.longitude);
            return object0 == null || !(object0 instanceof HeatMapItem) ? null : ((HeatMapItem)object0);
        }
        return null;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() {
        if(this.d == null) {
            this.d = this.b.a("HeatMapLayer");
        }
        return this.d;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IHeatMapLayer
    public HeatMapLayerOptions getOptions() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return 0;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean isDrawFinish() {
        return false;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IHeatMapLayer
    public void setOptions(HeatMapLayerOptions heatMapLayerOptions0) {
        this.h = heatMapLayerOptions0;
        HeatMapLayerOptions heatMapLayerOptions1 = this.h;
        if(heatMapLayerOptions1 != null) {
            this.e = heatMapLayerOptions1.getZIndex();
            this.c = this.h.isVisible();
        }
        this.f = true;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) {
    }
}

