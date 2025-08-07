package com.dji.industry.pilot.animate.flippers;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class FlipOutXAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "rotationX", new float[]{0.0f, 90.0f}), ObjectAnimator.ofFloat(view0, "alpha", new float[]{1.0f, 0.0f})});
    }
}

