package com.dji.industry.pilot.flightbase.map;

import android.os.Bundle;

public interface MapLifeCycle {
    void onCreate(Bundle arg1);

    void onDestroy();

    void onLowMemory();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle arg1);

    void onStart();

    void onStop();
}

