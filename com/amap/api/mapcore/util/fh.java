package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

class fh extends LinearLayout {
    private Bitmap a;
    private Bitmap b;
    private Bitmap c;
    private Bitmap d;
    private Bitmap e;
    private Bitmap f;
    private Bitmap g;
    private Bitmap h;
    private Bitmap i;
    private Bitmap j;
    private Bitmap k;
    private Bitmap l;
    private ImageView m;
    private ImageView n;
    private IAMapDelegate o;

    public fh(Context context0, IAMapDelegate iAMapDelegate0) {

        class com.amap.api.mapcore.util.fh.1 implements View.OnTouchListener {
            final fh a;

            com.amap.api.mapcore.util.fh.1() {
                fh.this = fh0;
                super();
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        }


        class com.amap.api.mapcore.util.fh.2 implements View.OnTouchListener {
            final fh a;

            com.amap.api.mapcore.util.fh.2(fh fh0) {
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        }

    }

    static IAMapDelegate a(fh fh0) {
    }

    public void a() {
    }

    public void a(float f) {
        try {
            if(((f < this.o.getMaxZoomLevel())) && ((f > this.o.getMinZoomLevel()))) {
                this.m.setImageBitmap(this.a);
                this.n.setImageBitmap(this.c);
                return;
            }
            if(f == this.o.getMinZoomLevel()) {
                this.n.setImageBitmap(this.d);
                this.m.setImageBitmap(this.a);
                return;
            }
            if(f == this.o.getMaxZoomLevel()) {
                this.m.setImageBitmap(this.b);
                this.n.setImageBitmap(this.c);
                return;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "ZoomControllerView", "setZoomBitmap");
            throwable0.printStackTrace();
            return;
        }
    }

    public void a(int v) {
    }

    public void a(boolean z) {
    }

    static Bitmap b(fh fh0) {
        return fh0.e;
    }

    static ImageView c(fh fh0) {
    }

    static Bitmap d(fh fh0) {
    }

    static Bitmap e(fh fh0) {
    }

    static ImageView f(fh fh0) {
    }

    static Bitmap g(fh fh0) {
        return fh0.c;
    }
}

