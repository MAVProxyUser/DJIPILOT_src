package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

public abstract class ak {
    protected final Context e;
    protected boolean f;
    protected MotionEvent g;
    protected MotionEvent h;
    protected float i;
    protected float j;
    protected long k;
    protected int l;
    protected int m;

    public ak(Context context0) {
        this.l = 0;
        this.m = 0;
        this.e = context0;
    }

    protected void a() {
    }

    public void a(int v, int v1) {
        this.l = v;
        this.m = v1;
    }

    protected abstract void a(int arg1, MotionEvent arg2);

    protected abstract void a(int arg1, MotionEvent arg2, int arg3, int arg4);

    protected void a(MotionEvent motionEvent0) {
    }

    public static PointF b(MotionEvent motionEvent0) {
        int v = motionEvent0.getPointerCount();
        float f = 0.0f;
        float f1 = 0.0f;
        for(int v1 = 0; v1 < v; ++v1) {
            f += motionEvent0.getX(v1);
            f1 += motionEvent0.getY(v1);
        }
        return new PointF(f / ((float)v), f1 / ((float)v));
    }

    public long b() {
    }

    public MotionEvent c() {
    }

    public boolean d(MotionEvent motionEvent0, int v, int v1) {
    }
}

