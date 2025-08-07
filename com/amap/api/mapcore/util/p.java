package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.OnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.amap.api.maps.model.AMapGestureListener;
import com.autonavi.base.ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class p {
    class a implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {
        float a;
        long b;
        final p c;
        private int d;
        private EAMapPlatformGestureInfo e;

        private a(p p0) {
        }

        a(p p0, com.amap.api.mapcore.util.p.1 p$10) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
            if(p.e(this.c) == 1) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo0 = this.e;
                eAMapPlatformGestureInfo0.mGestureState = 3;
                eAMapPlatformGestureInfo0.mGestureType = 7;
                eAMapPlatformGestureInfo0.mLocation = new float[]{motionEvent0.getX(), motionEvent0.getY()};
                int v = this.c.a.getEngineIDWithGestureInfo(this.e);
                this.c.a.onLongPress(v, motionEvent0);
                if(this.c.d != null) {
                    this.c.d.onLongPress(motionEvent0.getX(), motionEvent0.getY());
                }
            }
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onShowPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent0) {
        }
    }

    class b implements com.amap.api.mapcore.util.al.a {
        final p a;
        private EAMapPlatformGestureInfo b;

        private b(p p0) {
        }

        b(p p0, com.amap.api.mapcore.util.p.1 p$10) {
        }

        @Override  // com.amap.api.mapcore.util.al$a
        public boolean a(al al0) {
        }

        @Override  // com.amap.api.mapcore.util.al$a
        public boolean b(al al0) {
        }

        @Override  // com.amap.api.mapcore.util.al$a
        public void c(al al0) {
        }
    }

    class c implements com.amap.api.mapcore.util.am.a {
        final p a;
        private EAMapPlatformGestureInfo b;

        private c(p p0) {
        }

        c(p p0, com.amap.api.mapcore.util.p.1 p$10) {
        }

        @Override  // com.amap.api.mapcore.util.am$a
        public boolean a(am am0) {
        }

        @Override  // com.amap.api.mapcore.util.am$a
        public boolean b(am am0) {
        }

        @Override  // com.amap.api.mapcore.util.am$a
        public void c(am am0) {
        }
    }

    class d extends com.amap.api.mapcore.util.ao.a {
        final p a;
        private boolean b;
        private boolean c;
        private boolean d;
        private Point e;
        private float[] f;
        private float g;
        private float[] h;
        private float i;
        private EAMapPlatformGestureInfo j;

        private d(p p0) {
        }

        d(p p0, com.amap.api.mapcore.util.p.1 p$10) {
        }

        @Override  // com.amap.api.mapcore.util.ao$a
        public boolean a(ao ao0) {
        }

        @Override  // com.amap.api.mapcore.util.ao$a
        public boolean b(ao ao0) {
        }

        @Override  // com.amap.api.mapcore.util.ao$a
        public void c(ao ao0) {
        }
    }

    class e extends com.amap.api.mapcore.util.ap.b {
        EAMapPlatformGestureInfo a;
        final p b;

        private e(p p0) {
        }

        e(p p0, com.amap.api.mapcore.util.p.1 p$10) {
        }

        @Override  // com.amap.api.mapcore.util.ap$b
        public void a(ap ap0) {
        }
    }

    IAMapDelegate a;
    Context b;
    GestureDetector c;
    public AMapGestureListener d;
    private ao e;
    private am f;
    private al g;
    private ap h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private boolean o;
    private boolean p;
    private boolean q;
    private int r;
    private int s;
    private Handler t;

    public p(IAMapDelegate iAMapDelegate0) {
    }

    static int a(p p0) {
    }

    static boolean a(p p0, boolean z) {
    }

    public void a() {
        this.j = 0;
        this.l = 0;
        this.k = 0;
        this.m = 0;
        this.n = 0;
    }

    public void a(int v, int v1) {
    }

    public void a(AMapGestureListener aMapGestureListener0) {
    }

    public boolean a(MotionEvent motionEvent0) {
    }

    static int b(p p0) {
    }

    static boolean b(p p0, boolean z) {
    }

    public int b() {
    }

    static int c(p p0) {
    }

    static boolean c(p p0, boolean z) {
        p0.q = z;
        return z;
    }

    public int c() {
    }

    static boolean d(p p0) {
    }

    public void d() {
    }

    static int e(p p0) {
    }

    static boolean f(p p0) {
    }

    static int g(p p0) {
    }

    static int h(p p0) {
    }

    static boolean i(p p0) {
    }

    static boolean j(p p0) {
    }

    static int k(p p0) {
        return p0.j;
    }

    static int l(p p0) {
    }

    static int m(p p0) {
    }

    class com.amap.api.mapcore.util.p.1 {
    }

}

