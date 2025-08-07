package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class ff extends View {
    private String a;
    private int b;
    private IAMapDelegate c;
    private Paint d;
    private Paint e;
    private Rect f;
    private IPoint g;
    private float h;
    private final int[] i;

    public ff(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    public void a() {
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = null;
        this.g = null;
    }

    public void a(int v) {
    }

    public void a(String s) {
    }

    public void a(boolean z) {
    }

    public void b() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        if(this.a != null && !"".equals(this.a) && this.b != 0) {
            Point point0 = this.c.getWaterMarkerPositon();
            if(point0 == null) {
                return;
            }
            this.e.getTextBounds(this.a, 0, this.a.length(), this.f);
            int v = point0.x;
            int v1 = point0.y - this.f.height() + 5;
            canvas0.drawText(this.a, ((float)((this.b - this.f.width()) / 2 + v)), ((float)v1), this.e);
            float f = (float)(v1 + (this.f.height() - 5));
            canvas0.drawLine(((float)v), f - this.h * 2.0f, ((float)v), f + m.a, this.d);
            canvas0.drawLine(((float)v), f, ((float)(this.b + v)), f, this.d);
            canvas0.drawLine(((float)(v + this.b)), f - this.h * 2.0f, ((float)(v + this.b)), f + m.a, this.d);
        }
    }
}

