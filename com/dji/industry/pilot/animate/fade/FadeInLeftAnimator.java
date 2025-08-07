package com.dji.industry.pilot.animate.fade;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class FadeInLeftAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "alpha", new float[]{0.0f, 1.0f}), ObjectAnimator.ofFloat(view0, "translationX", new float[]{((float)(-view0.getWidth() / 4)), 0.0f})});
    }
}

