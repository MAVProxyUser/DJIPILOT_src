package com.dji.active.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.publics.DJIUI.DJITextView;

public class DJIStateTextView extends DJITextView {
    private float mStateAlpha;
    private View mView;

    public DJIStateTextView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.widget.TextView
    protected void drawableStateChanged() {
    }

    @Override  // android.widget.TextView
    public boolean hasOverlappingRendering() {
    }

    @Override  // android.view.View
    public void setAlpha(float f) {
    }

    public void setRelativeStateView(View view0) {
    }

    public void setRelativeStateView(View view0, float f) {
        this.mView = view0;
        this.mStateAlpha = f;
    }
}

