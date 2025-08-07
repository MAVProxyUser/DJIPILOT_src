package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

public class am extends ak {
    public interface a {
        boolean a(am arg1);

        boolean b(am arg1);

        void c(am arg1);
    }

    private static final PointF a;
    private final a b;
    private PointF c;
    private PointF d;
    private PointF n;
    private PointF o;

    static {
    }

    public am(Context context0, a am$a0) {
        super(context0);
        this.n = new PointF();
        this.o = new PointF();
        this.b = am$a0;
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a(int v, MotionEvent motionEvent0, int v1, int v2) {
    }

    @Override  // com.amap.api.mapcore.util.ak
    protected void a(MotionEvent motionEvent0) {
    }

    public PointF d() {
    }
}

