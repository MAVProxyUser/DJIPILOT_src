package com.mapbox.mapboxsdk.location.engine;

public interface LocationEngineCallback {
    void onFailure(Exception arg1);

    void onSuccess(Object arg1);
}

