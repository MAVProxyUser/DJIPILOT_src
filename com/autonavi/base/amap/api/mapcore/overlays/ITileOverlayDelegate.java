package com.autonavi.base.amap.api.mapcore.overlays;

import com.autonavi.amap.mapcore.interfaces.ITileOverlay;

public interface ITileOverlayDelegate extends ITileOverlay {
    void drawTiles();

    void onFling(boolean arg1);

    void onPause();

    void onResume();

    void reLoadTexture();

    void refresh(boolean arg1);
}

