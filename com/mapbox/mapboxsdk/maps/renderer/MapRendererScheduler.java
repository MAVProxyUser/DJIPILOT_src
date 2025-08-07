package com.mapbox.mapboxsdk.maps.renderer;

public interface MapRendererScheduler {
    void queueEvent(Runnable arg1);

    void requestRender();
}

