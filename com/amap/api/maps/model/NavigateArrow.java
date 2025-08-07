package com.amap.api.maps.model;

import android.text.TextUtils;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.autonavi.amap.mapcore.interfaces.INavigateArrow;
import java.lang.ref.WeakReference;
import java.util.List;

public class NavigateArrow extends BaseOverlay {
    private WeakReference glOverlayLayerRef;
    private INavigateArrow navigateArrowDelegate;
    private NavigateArrowOptions options;

    public NavigateArrow(IGlOverlayLayer iGlOverlayLayer0, NavigateArrowOptions navigateArrowOptions0) {
    }

    public NavigateArrow(INavigateArrow iNavigateArrow0) {
    }

    private void a() {
        IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.glOverlayLayerRef.get();
        if(!TextUtils.isEmpty(this.overlayName) && iGlOverlayLayer0 != null) {
            iGlOverlayLayer0.updateOption(this.overlayName, this.options);
        }
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getId() {
        try {
            if(this.navigateArrowDelegate != null) {
                return this.navigateArrowDelegate.getId();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
        return this.overlayName;
    }

    public List getPoints() {
    }

    @Deprecated
    public int getSideColor() {
        try {
            if(this.navigateArrowDelegate != null) {
                return this.navigateArrowDelegate.getSideColor();
            }
            if(this.options != null) {
                return this.options.getSideColor();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0;
        }
        return 0;
    }

    public int getTopColor() {
    }

    public float getWidth() {
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
        try {
            if(this.navigateArrowDelegate != null) {
                return this.navigateArrowDelegate.hashCodeRemote();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0;
        }
        return super.hashCode();
    }

    public boolean is3DModel() {
    }

    public boolean isVisible() {
    }

    public void remove() {
        try {
            if(this.navigateArrowDelegate != null) {
                this.navigateArrowDelegate.remove();
                return;
            }
            IGlOverlayLayer iGlOverlayLayer0 = (IGlOverlayLayer)this.glOverlayLayerRef.get();
            if(iGlOverlayLayer0 != null) {
                iGlOverlayLayer0.removeOverlay(this.overlayName);
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void set3DModel(boolean z) {
    }

    public void setPoints(List list0) {
    }

    public void setSideColor(int v) {
    }

    public void setTopColor(int v) {
        try {
            if(this.navigateArrowDelegate != null) {
                this.navigateArrowDelegate.setTopColor(v);
                return;
            }
            if(this.options != null) {
                this.options.topColor(v);
                this.a();
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }

    public void setVisible(boolean z) {
    }

    public void setWidth(float f) {
    }

    public void setZIndex(float f) {
    }
}

