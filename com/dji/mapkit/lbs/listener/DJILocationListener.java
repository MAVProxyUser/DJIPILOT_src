package com.dji.mapkit.lbs.listener;

import android.os.Bundle;
import com.dji.mapkit.core.models.DJILatLng;

public interface DJILocationListener {
    void onLocationChanged(DJILatLng arg1);

    void onLocationFailed(int arg1);

    void onProcessTypeChanged(int arg1);

    void onProviderDisabled(String arg1);

    void onProviderEnabled(String arg1);

    void onStatusChanged(String arg1, int arg2, Bundle arg3);
}

