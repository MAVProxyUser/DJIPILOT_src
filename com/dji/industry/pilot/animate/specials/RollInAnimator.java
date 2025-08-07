package com.dji.industry.pilot.animate.specials;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class RollInAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "alpha", new float[]{0.0f, 1.0f}), ObjectAnimator.ofFloat(view0, "translationX", new float[]{((float)(-(view0.getWidth() - view0.getPaddingLeft() - view0.getPaddingRight()))), 0.0f}), ObjectAnimator.ofFloat(view0, "rotation", new float[]{-120.0f, 0.0f})});
    }
}

