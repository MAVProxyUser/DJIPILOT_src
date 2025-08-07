package com.amap.api.maps.model;

import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.interfaces.IGroundOverlay;
import java.lang.ref.WeakReference;

public final class GroundOverlay extends BaseOverlay {
    private WeakReference glOverlayLayerRef;
    private float high;
    private IGroundOverlay iGroundOverlayDelegate;
    private GroundOverlayOptions options;
    private LatLng point;
    private float width;

    public GroundOverlay(IGlOverlayLayer iGlOverlayLayer0, GroundOverlayOptions groundOverlayOptions0) {
    }

    public GroundOverlay(IGroundOverlay iGroundOverlay0) {
    }

    private void a() {
    }

    public void destroy() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getBearing() {
    }

    public LatLngBounds getBounds() {
    }

    public float getHeight() {
        try {
            if(this.iGroundOverlayDelegate != null) {
                return this.iGroundOverlayDelegate.getHeight();
            }
            if(this.options != null) {
                return this.options.getHeight();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0.0f;
        }
        return 0.0f;
    }

    public String getId() {
        try {
            if(this.iGroundOverlayDelegate != null) {
                return this.iGroundOverlayDelegate.getId();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        return this.overlayName;
    }

    public LatLng getPosition() {
    }

    public float getTransparency() {
    }

    public float getWidth() {
        try {
            if(this.iGroundOverlayDelegate != null) {
                return this.iGroundOverlayDelegate.getWidth();
            }
            if(this.options != null) {
                return this.options.getWidth();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0.0f;
        }
        return 0.0f;
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isVisible() {
        try {
            if(this.iGroundOverlayDelegate != null) {
                return this.iGroundOverlayDelegate.isVisible();
            }
            if(this.options != null) {
                return this.options.isVisible();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return false;
        }
        return false;
    }

    public void remove() {
        try {
            if(this.iGroundOverlayDelegate != null) {
                this.iGroundOverlayDelegate.remove();
                return;
            }
            IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.glOverlayLayerRef.get();
            if(iGlOverlayLayer0 != null) {
                iGlOverlayLayer0.removeOverlay(this.overlayName);
            }
            if(this.options != null && this.options.getImage() != null) {
                this.options.getImage().recycle();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setBearing(float f) {
    }

    public void setDimensions(float f) {
        try {
            if(this.iGroundOverlayDelegate != null) {
                this.iGroundOverlayDelegate.setDimensions(f);
                return;
            }
            if(this.options != null) {
                LatLng latLng0 = this.point == null ? this.options.getLocation() : this.point;
                if(latLng0 == null) {
                    this.width = f;
                    return;
                }
                this.options.position(latLng0, f);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setDimensions(float f, float f1) {
    }

    public void setImage(BitmapDescriptor bitmapDescriptor0) {
    }

    public void setPosition(LatLng latLng0) {
        try {
            if(this.iGroundOverlayDelegate != null) {
                this.iGroundOverlayDelegate.setPosition(latLng0);
                return;
            }
            if(this.options != null && latLng0 != null) {
                float f = this.width > 0.0f ? this.width : this.options.getWidth();
                float f1 = this.high > 0.0f ? this.high : this.options.getHeight();
                if(f == 0.0f) {
                    this.point = latLng0;
                    return;
                }
                int v = Float.compare(f1, 0.0f);
                if(v == 0) {
                    this.options.position(latLng0, f);
                    this.a();
                    return;
                }
                if(v > 0) {
                    this.options.position(latLng0, f, f1);
                    this.a();
                    return;
                }
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds0) {
    }

    public void setTransparency(float f) {
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

