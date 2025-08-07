package com.amap.api.mapcore.util;

import android.content.Context;
import android.view.MotionEvent;

public class an {
    public interface a {
        boolean a(an arg1);

        boolean b(an arg1);

        void c(an arg1);
    }

    private int A;
    private final Context a;
    private final a b;
    private boolean c;
    private MotionEvent d;
    private MotionEvent e;
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private long q;
    private final float r;
    private float s;
    private float t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;
    private int z;

    public an(Context context0, a an$a0) {
    }

    private static float a(MotionEvent motionEvent0, int v) {
    }

    private int a(MotionEvent motionEvent0, int v, int v1) {
    }

    public MotionEvent a() {
    }

    public void a(int v, int v1) {
    }

    public boolean a(MotionEvent motionEvent0) {
    }

    private static float b(MotionEvent motionEvent0, int v) {
        if(v < 0) {
            return 1.401298E-45f;
        }
        if(v == 0) {
            return motionEvent0.getRawY();
        }
        float f = motionEvent0.getRawY() - motionEvent0.getY();
        return motionEvent0.getY(v) + f;
    }

    private void b(MotionEvent motionEvent0) {
    }

    public float b() {
        return this.f;
    }

    public float c() {
    }

    public float d() {
    }

    public float e() {
    }

    public float f() {
    }

    public float g() {
    }

    public float h() {
    }

    public float i() {
    }

    public float j() {
    }

    public long k() {
    }

    private void l() {
    }
}

