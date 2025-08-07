package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

public class AlphaInAnimation implements BaseAnimation {
    private static final float DEFAULT_ALPHA_FROM;
    private final float mFrom;

    public AlphaInAnimation() {
    }

    public AlphaInAnimation(float f) {
    }

    @Override  // com.chad.library.adapter.base.animation.BaseAnimation
    public Animator[] getAnimators(View view0) {
        return new Animator[]{ObjectAnimator.ofFloat(view0, "alpha", new float[]{this.mFrom, 1.0f})};
    }
}

