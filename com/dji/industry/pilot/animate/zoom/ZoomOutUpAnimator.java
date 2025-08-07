package com.dji.industry.pilot.animate.zoom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class ZoomOutUpAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "alpha", new float[]{1.0f, 1.0f, 0.0f}), ObjectAnimator.ofFloat(view0, "scaleX", new float[]{1.0f, 0.475f, 0.1f}), ObjectAnimator.ofFloat(view0, "scaleY", new float[]{1.0f, 0.475f, 0.1f}), ObjectAnimator.ofFloat(view0, "translationY", new float[]{0.0f, 60.0f, ((float)(-view0.getBottom()))})});
    }
}

