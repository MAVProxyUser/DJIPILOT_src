package com.dji.mapkit.mapbox.offlinemap.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class RegionSelectView extends View {
    private Rect aNW;
    private Paint cnG;
    private int cnH;
    private int cnI;
    private PorterDuffXfermode ght;
    private int ghu;
    private RectF hfG;
    private float hfH;
    private boolean mDirty;
    private Paint mPaint;

    public RegionSelectView(Context context0) {
    }

    public RegionSelectView(Context context0, AttributeSet attributeSet0) {
    }

    public RegionSelectView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RegionSelectView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public int getBorderColor() {
        return this.cnH;
    }

    public int getBorderWidth() {
    }

    public float getExpectWidth() {
    }

    public int getMaskColor() {
    }

    public RectF getSelectedRect() {
    }

    private void init(Context context0) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setBorderColor(int v) {
    }

    public void setBorderWidth(int v) {
        this.cnI = v;
        this.postInvalidate();
    }

    public void setExpectWidth(float f) {
    }

    public void setMaskColor(int v) {
        this.ghu = v;
        this.postInvalidate();
    }
}

