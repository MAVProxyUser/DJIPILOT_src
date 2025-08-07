package com.amap.api.maps.model;

import android.text.TextUtils;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.interfaces.IArc;
import java.lang.ref.WeakReference;

public final class Arc extends BaseOverlay {
    private WeakReference glOverlayLayerRef;
    private IArc iArcDel;
    private ArcOptions options;

    public Arc(IGlOverlayLayer iGlOverlayLayer0, ArcOptions arcOptions0) {
    }

    public Arc(IArc iArc0) {
    }

    private void a() {
        try {
            IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.glOverlayLayerRef.get();
            if(!TextUtils.isEmpty(this.overlayName) && iGlOverlayLayer0 != null) {
                iGlOverlayLayer0.updateOption(this.overlayName, this.options);
            }
        }
        catch(Throwable unused_ex) {
        }
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getId() {
        try {
            if(this.iArcDel != null) {
                return this.iArcDel.getId();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        return this.overlayName;
    }

    public int getStrokeColor() {
    }

    public float getStrokeWidth() {
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
        try {
            if(this.iArcDel != null) {
                return this.iArcDel.hashCodeRemote();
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

    public void setStrokeColor(int v) {
    }

    public void setStrokeWidth(float f) {
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

