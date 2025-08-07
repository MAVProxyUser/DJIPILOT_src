package com.autonavi.amap.mapcore.interfaces;

public interface ITileOverlay {
    void clearTileCache();

    void destroy(boolean arg1);

    boolean equalsRemote(ITileOverlay arg1);

    String getId();

    float getZIndex();

    int hashCodeRemote();

    boolean isVisible();

    void remove();

    void setVisible(boolean arg1);

    void setZIndex(float arg1);
}

