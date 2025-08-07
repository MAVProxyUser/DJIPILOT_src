package com.amap.api.mapcore.util;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.amap.api.maps.model.Marker;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class aa implements SensorEventListener {
    private SensorManager a;
    private Sensor b;
    private long c;
    private float d;
    private Context e;
    private IAMapDelegate f;
    private Marker g;
    private boolean h;

    public aa(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    static float a(aa aa0, float f) {
    }

    public static int a(Context context0) {
    }

    static long a(aa aa0, long v) {
    }

    static Context a(aa aa0) {
    }

    public void a() {
    }

    public void a(Marker marker0) {
    }

    public void a(boolean z) {
    }

    static float b(aa aa0) {
    }

    public void b() {
    }

    static Marker c(aa aa0) {
    }

    static boolean d(aa aa0) {
    }

    static IAMapDelegate e(aa aa0) {
        return aa0.f;
    }

    @Override  // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor0, int v) {
    }

    @Override  // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent0) {

        class com.amap.api.mapcore.util.aa.1 implements Runnable {
            final SensorEvent a;
            final aa b;

            com.amap.api.mapcore.util.aa.1(SensorEvent sensorEvent0) {
                aa.this = aa0;
                this.a = sensorEvent0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }
}

