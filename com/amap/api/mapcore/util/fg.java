package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class fg extends View {
    private Bitmap a;
    private Bitmap b;
    private Bitmap c;
    private Bitmap d;
    private Bitmap e;
    private Bitmap f;
    private Paint g;
    private boolean h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private Context s;
    private float t;
    private float u;
    private boolean v;

    public fg(Context context0, IAMapDelegate iAMapDelegate0) {

        class com.amap.api.mapcore.util.fg.1 implements Runnable {
            final fg a;

            com.amap.api.mapcore.util.fg.1(fg fg0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static Context a(fg fg0) {
    }

    public void a() {
    }

    public void a(int v) {
        this.n = 0;
        this.k = v;
        this.d();
    }

    public void a(int v, float f) {
    }

    public void a(String s, int v) {
    }

    public void a(boolean z) {
    }

    static Bitmap b(fg fg0) {
        return fg0.c;
    }

    public Bitmap b() {
    }

    public void b(int v) {
    }

    public void b(boolean z) {
        if(this.r != z) {
            this.r = z;
            if(!z) {
                this.j = this.a.getWidth();
                this.i = this.a.getHeight();
            }
            else if(this.h) {
                Bitmap bitmap0 = this.d;
                if(bitmap0 != null) {
                    this.j = bitmap0.getWidth();
                    this.i = this.d.getHeight();
                    return;
                }
            }
            else {
                Bitmap bitmap1 = this.c;
                if(bitmap1 != null) {
                    this.j = bitmap1.getWidth();
                    this.i = this.c.getHeight();
                    return;
                }
            }
        }
    }

    static Bitmap c(fg fg0) {
    }

    public Point c() {
    }

    public void c(int v) {
    }

    public float d(int v) {
    }

    public void d() {
    }

    public boolean e() {
    }

    private void f() {
    }

    private void g() {
    }

    private void h() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        try {
            if(this.getWidth() != 0 && this.getHeight() != 0) {
                if(this.b == null) {
                    return;
                }
                if(!this.q) {
                    this.f();
                    this.q = true;
                }
                canvas0.drawBitmap(this.b(), ((float)this.l), ((float)this.m), this.g);
                return;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "WaterMarkerView", "onDraw");
            throwable0.printStackTrace();
            return;
        }
    }
}

