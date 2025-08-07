package com.google.android.exoplayer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public final class AspectRatioFrameLayout extends FrameLayout {
    private static final float MAX_ASPECT_RATIO_DEFORMATION_FRACTION;
    private float videoAspectRatio;

    public AspectRatioFrameLayout(Context context0) {
    }

    public AspectRatioFrameLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    public void setAspectRatio(float f) {
    }
}

