package com.dji.mapkit.lbs.listener;

public interface DJIGpsStatusListener {
    void onGpsFirstFix();

    void onGpsLocationStarted();

    void onGpsLocationStopped();

    void onGpsRealSatelliteCount(int arg1);
}

