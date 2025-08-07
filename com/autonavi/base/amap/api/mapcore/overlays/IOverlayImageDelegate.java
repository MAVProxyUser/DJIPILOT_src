package com.autonavi.base.amap.api.mapcore.overlays;

import android.graphics.Rect;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.amap.mapcore.interfaces.IOverlayImage;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.interfaces.IAnimation;

public interface IOverlayImageDelegate extends IOverlayImage {
    boolean calFPoint();

    boolean checkInBounds();

    void drawMarker(IAMapDelegate arg1);

    void drawMarker(IAMapDelegate arg1, float[] arg2, int arg3, float arg4);

    IAnimation getIAnimation();

    IMarkerAction getIMarkerAction();

    Rect getRect();

    int getTextureId();

    boolean isAllowLow();

    boolean isBelowMaskLayer();

    boolean isInfoWindowShown();

    boolean isOnTap();

    void loadTexture(IAMapDelegate arg1);

    void reLoadTexture();

    void setOnTap(boolean arg1);
}

