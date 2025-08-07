package com.amap.api.maps.model;

import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.interfaces.IPolyline;
import java.lang.ref.WeakReference;
import java.util.List;

public class Polyline extends BaseOverlay {
    private WeakReference glOverlayLayerRef;
    private PolylineOptions options;
    private IPolyline polylineDelegate;

    public Polyline(IGlOverlayLayer iGlOverlayLayer0, PolylineOptions polylineOptions0) {
        this.glOverlayLayerRef = new WeakReference(iGlOverlayLayer0);
        this.options = polylineOptions0;
    }

    public Polyline(IGlOverlayLayer iGlOverlayLayer0, PolylineOptions polylineOptions0, String s) {
    }

    public Polyline(IPolyline iPolyline0) {
        this.polylineDelegate = iPolyline0;
    }

    private void a() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getColor() {
    }

    public String getId() {
        try {
            if(this.polylineDelegate != null) {
                return this.polylineDelegate.getId();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        return this.overlayName;
    }

    public LatLng getNearestLatLng(LatLng latLng0) {
    }

    public PolylineOptions getOptions() {
    }

    public List getPoints() {
    }

    public float getShownRatio() {
    }

    public float getWidth() {
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isDottedLine() {
        IPolyline iPolyline0 = this.polylineDelegate;
        if(iPolyline0 != null) {
            return iPolyline0.isDottedLine();
        }
        return this.options == null ? false : this.options.isDottedLine();
    }

    public boolean isGeodesic() {
    }

    public boolean isVisible() {
    }

    public void remove() {
    }

    public void setAboveMaskLayer(boolean z) {
    }

    public void setColor(int v) {
        try {
            if(this.polylineDelegate != null) {
                this.polylineDelegate.setColor(v);
                return;
            }
            if(this.options != null) {
                this.options.color(v);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setCustemTextureIndex(List list0) {
        IPolyline iPolyline0 = this.polylineDelegate;
        if(iPolyline0 != null) {
            iPolyline0.setCustemTextureIndex(list0);
            return;
        }
        synchronized(this) {
            if(this.options != null) {
                this.options.setCustomTextureIndex(list0);
                this.a();
            }
            return;
        }
    }

    public void setCustomTexture(BitmapDescriptor bitmapDescriptor0) {
    }

    public void setCustomTextureList(List list0) {
    }

    public void setDottedLine(boolean z) {
    }

    public void setGeodesic(boolean z) {
    }

    protected void setOptionPointList(Object object0) {
    }

    public void setOptions(PolylineOptions polylineOptions0) {
    }

    public void setPoints(List list0) {
    }

    public void setShownRange(float f, float f1) {
        try {
            if(this.polylineDelegate != null) {
                this.polylineDelegate.setShowRange(f, f1);
                return;
            }
            if(this.options != null) {
                this.options.setShownRange(f, f1);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setShownRatio(float f) {
    }

    public void setTransparency(float f) {
    }

    public void setVisible(boolean z) {
    }

    public void setWidth(float f) {
        try {
            if(this.polylineDelegate != null) {
                this.polylineDelegate.setWidth(f);
                return;
            }
            if(this.options != null) {
                this.options.width(f);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setZIndex(float f) {
    }
}

