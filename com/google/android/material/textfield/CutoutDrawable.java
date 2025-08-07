package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

class CutoutDrawable extends GradientDrawable {
    private final RectF cutoutBounds;
    private final Paint cutoutPaint;
    private int savedLayer;

    @Override  // android.graphics.drawable.GradientDrawable
    public void draw(Canvas canvas0) {
    }

    boolean hasCutout() {
    }

    private void postDraw(Canvas canvas0) {
    }

    private void preDraw(Canvas canvas0) {
        Drawable.Callback drawable$Callback0 = this.getCallback();
        if(this.useHardwareLayer(drawable$Callback0)) {
            ((View)drawable$Callback0).setLayerType(2, null);
            return;
        }
        this.saveCanvasLayer(canvas0);
    }

    void removeCutout() {
    }

    private void saveCanvasLayer(Canvas canvas0) {
    }

    void setCutout(float f, float f1, float f2, float f3) {
    }

    void setCutout(RectF rectF0) {
    }

    private void setPaintStyles() {
    }

    private boolean useHardwareLayer(Drawable.Callback drawable$Callback0) {
    }
}

