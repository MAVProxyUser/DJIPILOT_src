package com.dji.industry.pandora.uikit.bubbleview.widget;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;

public final class TintedBitmapDrawable extends BitmapDrawable {
    private int alpha;
    private int tint;

    public TintedBitmapDrawable(Resources resources0, int v, int v1) {
    }

    public TintedBitmapDrawable(Resources resources0, Bitmap bitmap0, int v) {
        super(resources0, bitmap0);
        this.tint = v;
        this.alpha = Color.alpha(v);
    }

    @Override  // android.graphics.drawable.BitmapDrawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTint(int v) {
    }
}

