package com.loc;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

public final class dx implements SensorEventListener {
    SensorManager a;
    Sensor b;
    Sensor c;
    Sensor d;
    public boolean e;
    public double f;
    public float g;
    Handler h;
    double i;
    double j;
    double k;
    double l;
    double[] m;
    volatile double n;
    long o;
    long p;
    final int q;
    final int r;
    private Context s;
    private float t;
    private float u;

    public dx(Context context0) {
        this.s = null;
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = 0.0;
        this.g = 0.0f;
        this.t = 1013.25f;
        this.u = 0.0f;
        this.h = new Handler();
        this.i = 0.0;
        this.j = 0.0;
        this.k = 0.0;
        this.l = 0.0;
        this.m = new double[3];
        this.n = 0.0;
        this.o = 0L;
        this.p = 0L;
        this.q = 100;
        this.r = 30;
        try {
            this.s = context0;
            if(this.a == null) {
                this.a = (SensorManager)this.s.getSystemService("sensor");
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "AMapSensorManager", "<init>");
            return;
        }
        try {
            this.b = this.a.getDefaultSensor(6);
        }
        catch(Throwable unused_ex) {
        }
        try {
            this.c = this.a.getDefaultSensor(11);
        }
        catch(Throwable unused_ex) {
        }
        try {
            this.d = this.a.getDefaultSensor(1);
        }
        catch(Throwable unused_ex) {
        }
    }

    public final void a() {
    }

    public final void b() {
    }

    public final float c() {
    }

    public final double d() {
    }

    public final void e() {
    }

    @Override  // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor0, int v) {
    }

    @Override  // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent0) {
    }
}

