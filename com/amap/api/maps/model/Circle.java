package com.amap.api.maps.model;

import android.text.TextUtils;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.interfaces.ICircle;
import java.lang.ref.WeakReference;
import java.util.List;

public final class Circle extends BaseOverlay {
    WeakReference a;
    private ICircle iCircleDel;
    private CircleOptions options;

    public Circle(IGlOverlayLayer iGlOverlayLayer0, CircleOptions circleOptions0) {
    }

    public Circle(ICircle iCircle0) {
    }

    private void a() {
        try {
            IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.a.get();
            if(iGlOverlayLayer0 != null) {
                iGlOverlayLayer0.processCircleHoleOption(this.options);
            }
            if(!TextUtils.isEmpty(this.overlayName) && iGlOverlayLayer0 != null) {
                iGlOverlayLayer0.updateOption(this.overlayName, this.options);
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    public boolean contains(LatLng latLng0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof Circle))) {
            try {
                if(this.iCircleDel != null) {
                    return this.iCircleDel.equalsRemote(((Circle)object0).iCircleDel);
                }
                return super.equals(object0) ? true : ((Circle)object0).getId() == this.getId();
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
                return false;
            }
            return true;
        }
        return false;
    }

    public LatLng getCenter() {
    }

    public int getFillColor() {
    }

    public List getHoleOptions() {
    }

    public String getId() {
    }

    public double getRadius() {
    }

    public int getStrokeColor() {
    }

    public int getStrokeDottedLineType() {
    }

    public float getStrokeWidth() {
        try {
            if(this.iCircleDel != null) {
                return this.iCircleDel.getStrokeWidth();
            }
            if(this.options != null) {
                return this.options.getStrokeWidth();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0.0f;
        }
        return 0.0f;
    }

    public float getZIndex() {
        try {
            if(this.iCircleDel != null) {
                return this.iCircleDel.getZIndex();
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
        try {
            if(this.iCircleDel != null) {
                return this.iCircleDel.hashCodeRemote();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0;
        }
        return super.hashCode();
    }

    public boolean isVisible() {
    }

    public void remove() {
    }

    public void setCenter(LatLng latLng0) {
    }

    public void setFillColor(int v) {
    }

    public void setHoleOptions(List list0) {
    }

    public void setRadius(double f) {
    }

    public void setStrokeColor(int v) {
    }

    public void setStrokeDottedLineType(int v) {
    }

    public void setStrokeWidth(float f) {
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

