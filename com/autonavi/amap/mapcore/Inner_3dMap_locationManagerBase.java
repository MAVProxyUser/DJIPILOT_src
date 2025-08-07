package com.autonavi.amap.mapcore;

public interface Inner_3dMap_locationManagerBase {
    void destroy();

    Inner_3dMap_location getLastKnownLocation();

    void setLocationListener(Inner_3dMap_locationListener arg1);

    void setLocationOption(Inner_3dMap_locationOption arg1);

    void startLocation();

    void stopLocation();

    void unRegisterLocationListener(Inner_3dMap_locationListener arg1);
}

