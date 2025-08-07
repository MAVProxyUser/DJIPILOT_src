package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

public class ap extends aj {
    public interface a {
        void a(ap arg1);

        boolean b(ap arg1);
    }

    public static class b implements a {
        @Override  // com.amap.api.mapcore.util.ap$a
        public void a(ap ap0) {
        }

        @Override  // com.amap.api.mapcore.util.ap$a
        public boolean b(ap ap0) {
            return true;
        }
    }

    private final a n;
    private boolean o;
    private static final PointF p;
    private PointF q;
    private PointF r;
    private PointF s;
    private PointF t;

    static {
        ap.p = new PointF();
    }

    public ap(Context context0, a ap$a0) {
        super(context0);
        this.s = new PointF();
        this.t = new PointF();
        this.n = ap$a0;
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a() {
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a(int v, MotionEvent motionEvent0, int v1, int v2) {
    }

    @Override  // com.amap.api.mapcore.util.aj
    protected void a(MotionEvent motionEvent0) {
    }

    public float d() {
        return this.s.x;
    }

    public float e() {
        return this.s.y;
    }
}

