package com.dji.industry.pandora.uikit.bubbleview.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

public class LeRoundRectDrawable2 extends Drawable {
    private final Paint mPaint;
    private float vf;
    private final RectF vg;
    private final Rect vh;
    private float vj;
    private boolean vk;
    private boolean vl;

    public LeRoundRectDrawable2(int v, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z, boolean z1) {
    }

    float aQ() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override  // android.graphics.drawable.Drawable
    public void getOutline(Outline outline0) {
        outline0.setRoundRect(this.vh, this.vf);
    }

    public Paint getPaint() {
    }

    public float getRadius() {
        return this.vf;
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setColor(int v) {
        this.mPaint.setColor(v);
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    void setRadius(float f) {
        if(f == this.vf) {
            return;
        }
        this.vf = f;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        this.invalidateSelf();
    }
}

