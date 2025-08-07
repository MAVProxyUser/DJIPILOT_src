package com.autonavi.base.amap.mapcore;

public interface IAMapEngineCallback {
    void OnIndoorBuildingActivity(int arg1, byte[] arg2);

    void cancelRequireMapData(Object arg1);

    int generateRequestId();

    void onMapRender(int arg1, int arg2);

    void reloadMapResource(int arg1, String arg2, int arg3);

    byte[] requireCharBitmap(int arg1, int arg2, int arg3);

    byte[] requireCharsWidths(int arg1, int[] arg2, int arg3, int arg4);

    void requireMapData(int arg1, byte[] arg2);

    int requireMapDataAsyn(int arg1, byte[] arg2);

    void requireMapRender(int arg1, int arg2, int arg3);

    byte[] requireMapResource(int arg1, String arg2);
}

