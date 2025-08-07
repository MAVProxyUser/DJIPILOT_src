package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;

public class fb extends ScrollView {
    public interface a {
        void a(int arg1);
    }

    public static final String a;
    int b;
    private Context c;
    private LinearLayout d;
    private int e;
    private List f;
    private int g;
    private int h;
    private Bitmap i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private Runnable p;
    private int q;
    private a r;

    static {
        fb.a = fb.class.getSimpleName();
    }

    public fb(Context context0) {
    }

    public static int a(Context context0, float f) {
    }

    public static int a(View view0) {
    }

    static int a(fb fb0) {
    }

    static int a(fb fb0, int v) {
    }

    private void a(int v) {
    }

    private void a(Context context0) {

        class com.amap.api.mapcore.util.fb.1 implements Runnable {
            final fb a;

            com.amap.api.mapcore.util.fb.1(fb fb0) {
            }

            @Override
            public void run() {

                class com.amap.api.mapcore.util.fb.1.1 implements Runnable {
                    final int a;
                    final int b;
                    final com.amap.api.mapcore.util.fb.1 c;

                    com.amap.api.mapcore.util.fb.1.1(com.amap.api.mapcore.util.fb.1 fb$10, int v, int v1) {
                    }

                    @Override
                    public void run() {
                    }
                }


                class com.amap.api.mapcore.util.fb.1.2 implements Runnable {
                    final int a;
                    final int b;
                    final com.amap.api.mapcore.util.fb.1 c;

                    com.amap.api.mapcore.util.fb.1.2(com.amap.api.mapcore.util.fb.1 fb$10, int v, int v1) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void a() {
        this.o = this.getScrollY();
        this.postDelayed(this.p, ((long)this.q));
    }

    public void a(a fb$a0) {
    }

    public void a(String s) {
        if(this.f != null && this.f.size() != 0) {
            int v = this.f.indexOf(s);
            int v1 = this.f.size() - this.m - 1 - v;
            this.b = this.m + v1;
            this.post(new Runnable(v1) {
                final int a;
                final fb b;

                {
                    fb.this = fb0;
                    this.a = v;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
    }

    public void a(boolean z) {
    }

    public void a(String[] arr_s) {
    }

    static int b(fb fb0) {
    }

    private TextView b(String s) {
    }

    public static void b(View view0) {
    }

    public void b() {
    }

    static int c(fb fb0) {
    }

    public int c() {
    }

    static void d(fb fb0) {
    }

    public boolean d() {
    }

    static Runnable e(fb fb0) {
    }

    private void e() {
        if(this.f != null && this.f.size() != 0) {
            this.d.removeAllViews();
            this.n = this.m * 2 + 1;
            for(int v = this.f.size() - 1; v >= 0; --v) {
                this.d.addView(this.b(((String)this.f.get(v))));
            }
            this.a(0);
        }
    }

    static int f(fb fb0) {
    }

    private int[] f() {
    }

    @Override  // android.widget.ScrollView
    public void fling(int v) {
    }

    static int g(fb fb0) {
    }

    private void g() {
    }

    static Bitmap h(fb fb0) {
        return fb0.i;
    }

    static int[] i(fb fb0) {
    }

    static int j(fb fb0) {
        return fb0.h;
    }

    static int k(fb fb0) {
    }

    static int l(fb fb0) {
    }

    @Override  // android.view.View
    protected void onScrollChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.ScrollView
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.h = v;
        try {
            this.setBackgroundDrawable(null);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.widget.ScrollView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {

        class com.amap.api.mapcore.util.fb.2 extends Drawable {
            final fb a;

            com.amap.api.mapcore.util.fb.2(fb fb0) {
            }

            private void a(Canvas canvas0) {
            }

            private void b(Canvas canvas0) {
            }

            private void c(Canvas canvas0) {
                Paint paint0 = new Paint();
                Rect rect0 = canvas0.getClipBounds();
                paint0.setColor(fb.k(this.a));
                paint0.setStyle(Paint.Style.STROKE);
                paint0.setStrokeWidth(((float)fb.l(this.a)));
                canvas0.drawRect(rect0, paint0);
            }

            @Override  // android.graphics.drawable.Drawable
            public void draw(Canvas canvas0) {
            }

            @Override  // android.graphics.drawable.Drawable
            public int getOpacity() {
            }

            @Override  // android.graphics.drawable.Drawable
            public void setAlpha(int v) {
            }

            @Override  // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter0) {
            }
        }

    }
}

