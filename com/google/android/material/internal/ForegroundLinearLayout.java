package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.LinearLayoutCompat;

public class ForegroundLinearLayout extends LinearLayoutCompat {
    private Drawable foreground;
    boolean foregroundBoundsChanged;
    private int foregroundGravity;
    protected boolean mForegroundInPadding;
    private final Rect overlayBounds;
    private final Rect selfBounds;

    public ForegroundLinearLayout(Context context0) {
    }

    public ForegroundLinearLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ForegroundLinearLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.View
    public void drawableHotspotChanged(float f, float f1) {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if(this.foreground != null && (this.foreground.isStateful())) {
            this.foreground.setState(this.getDrawableState());
        }
    }

    @Override  // android.view.View
    public Drawable getForeground() {
    }

    @Override  // android.view.View
    public int getForegroundGravity() {
    }

    @Override  // android.view.ViewGroup
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.foreground;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.foregroundBoundsChanged = true;
    }

    @Override  // android.view.View
    public void setForeground(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setForegroundGravity(int v) {
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }
}

