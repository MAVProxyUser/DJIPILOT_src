package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver.OnScrollChangedListener;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;

public class InterpolateOnScrollPositionChangeHelper {
    private final int[] containerLocation;
    private ScrollView containingScrollView;
    private MaterialShapeDrawable materialShapeDrawable;
    private final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final int[] scrollLocation;
    private View shapedView;

    public InterpolateOnScrollPositionChangeHelper(View view0, MaterialShapeDrawable materialShapeDrawable0, ScrollView scrollView0) {
    }

    public void setContainingScrollView(ScrollView scrollView0) {
    }

    public void setMaterialShapeDrawable(MaterialShapeDrawable materialShapeDrawable0) {
    }

    public void startListeningForScrollChanges(ViewTreeObserver viewTreeObserver0) {
    }

    public void stopListeningForScrollChanges(ViewTreeObserver viewTreeObserver0) {
    }

    public void updateInterpolationForScreenPosition() {
    }

    class com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.1 implements ViewTreeObserver.OnScrollChangedListener {
        com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.1(InterpolateOnScrollPositionChangeHelper interpolateOnScrollPositionChangeHelper0) {
        }

        @Override  // android.view.ViewTreeObserver$OnScrollChangedListener
        public void onScrollChanged() {
        }
    }

}

