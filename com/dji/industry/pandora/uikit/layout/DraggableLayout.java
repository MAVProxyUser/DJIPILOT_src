package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

public class DraggableLayout extends RelativeLayout {
    private boolean chy;
    protected int mDeltaX;
    protected int mDeltaY;
    protected int mHeight;
    private boolean mIsDragging;
    protected int mWidth;

    public DraggableLayout(Context context0) {
        super(context0);
        this.mDeltaX = 0;
        this.mDeltaY = 0;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mIsDragging = false;
        this.chy = false;
    }

    public DraggableLayout(Context context0, AttributeSet attributeSet0) {
    }

    public DraggableLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mDeltaX = 0;
        this.mDeltaY = 0;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mIsDragging = false;
        this.chy = false;
    }

    public boolean isDraggable() {
    }

    public boolean mZ() {
        return this.mIsDragging;
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setDraggable(boolean z) {
    }

    protected void trackMotion(MotionEvent motionEvent0) {
    }

    protected void trackXY(float f, float f1) {
    }
}

