package com.dji.industry.pilot.animate.attention;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class ShakeAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "translationX", new float[]{0.0f, 25.0f, -25.0f, 25.0f, -25.0f, 15.0f, -15.0f, 6.0f, -6.0f, 0.0f})});
    }
}

