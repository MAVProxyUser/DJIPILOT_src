package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

public abstract class aj extends ak {
    protected float a;
    protected float b;
    protected float c;
    protected float d;
    private final float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private float t;
    private float u;
    private float v;

    public aj(Context context0) {
    }

    protected static float a(MotionEvent motionEvent0, int v, int v1) {
    }

    public PointF a(int v) {
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a(MotionEvent motionEvent0) {
    }

    protected static float b(MotionEvent motionEvent0, int v, int v1) {
        float f = ((float)v1) + motionEvent0.getY() - motionEvent0.getRawY();
        return v >= motionEvent0.getPointerCount() ? 0.0f : motionEvent0.getY(v) + f;
    }

    protected boolean c(MotionEvent motionEvent0, int v, int v1) {
    }
}

