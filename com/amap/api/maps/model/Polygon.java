package com.amap.api.maps.model;

import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.interfaces.IPolygon;
import java.lang.ref.WeakReference;
import java.util.List;

public final class Polygon extends BaseOverlay {
    private WeakReference glOverlayLayerRef;
    private PolygonOptions options;
    private IPolygon polygonDelegate;

    public Polygon(IGlOverlayLayer iGlOverlayLayer0, PolygonOptions polygonOptions0) {
    }

    public Polygon(IPolygon iPolygon0) {
    }

    private void a() {
    }

    public boolean contains(LatLng latLng0) {
        try {
            if(this.polygonDelegate != null) {
                return this.polygonDelegate.contains(latLng0);
            }
            IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.glOverlayLayerRef.get();
            if(iGlOverlayLayer0 != null) {
                return iGlOverlayLayer0.IsPolygonContainsPoint(this.options, latLng0);
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return false;
        }
        return false;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getFillColor() {
    }

    public List getHoleOptions() {
        try {
            if(this.polygonDelegate != null) {
                return this.polygonDelegate.getHoleOptions();
            }
            if(this.options != null) {
                return this.options.getHoleOptions();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        return null;
    }

    public String getId() {
    }

    public List getPoints() {
    }

    public int getStrokeColor() {
        try {
            if(this.polygonDelegate != null) {
                return this.polygonDelegate.getStrokeColor();
            }
            if(this.options != null) {
                return this.options.getStrokeColor();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0;
        }
        return 0;
    }

    public float getStrokeWidth() {
    }

    public float getZIndex() {
        try {
            if(this.polygonDelegate != null) {
                return this.polygonDelegate.getZIndex();
            }
            if(this.options != null) {
                return this.options.getZIndex();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0.0f;
        }
        return 0.0f;
    }

    @Override
    public int hashCode() {
    }

    public boolean isVisible() {
    }

    public void remove() {
    }

    public void setFillColor(int v) {
        try {
            if(this.polygonDelegate != null) {
                this.polygonDelegate.setFillColor(v);
                return;
            }
            if(this.options != null) {
                this.options.fillColor(v);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setHoleOptions(List list0) {
    }

    protected void setOptionPointList(Object object0) {
    }

    public void setPoints(List list0) {
    }

    public void setStrokeColor(int v) {
    }

    public void setStrokeWidth(float f) {
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

