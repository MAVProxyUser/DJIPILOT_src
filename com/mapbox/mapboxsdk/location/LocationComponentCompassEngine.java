package com.mapbox.mapboxsdk.location;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import java.util.List;

class LocationComponentCompassEngine implements SensorEventListener, CompassEngine {
    private static final String TAG;
    private final WindowManager hjH;
    static final int icI;
    private static final float icJ;
    private final SensorManager icK;
    private final List icL;
    private Sensor icM;
    private Sensor icN;
    private Sensor icO;
    private float[] icP;
    private float[] icQ;
    private float[] icR;
    private float icS;
    private int icT;
    private long icU;
    private float[] icV;
    private float[] icW;

    LocationComponentCompassEngine(WindowManager windowManager0, SensorManager sensorManager0) {
    }

    private float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, float[] arr_f1) {
    }

    @Override  // com.mapbox.mapboxsdk.location.CompassEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassListener compassListener0) {
    }

    private float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SensorEvent sensorEvent0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.CompassEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassListener compassListener0) {
    }

    private void bg(float f) {
    }

    @Override  // com.mapbox.mapboxsdk.location.CompassEngine
    public float cqx() {
    }

    @Override  // com.mapbox.mapboxsdk.location.CompassEngine
    public int cqy() {
        return this.icT;
    }

    private void crE() {
    }

    private void crF() {
    }

    private boolean crG() {
        return this.icM != null;
    }

    @Override  // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor0, int v) {
        if(this.icT != v) {
            for(Object object0: this.icL) {
                ((CompassListener)object0).AU(v);
            }
            this.icT = v;
        }
    }

    @Override  // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent0) {
    }

    private void updateOrientation() {
    }
}

