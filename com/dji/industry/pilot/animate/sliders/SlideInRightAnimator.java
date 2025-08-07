package com.dji.industry.pilot.animate.sliders;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class SlideInRightAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        int v = ((ViewGroup)view0.getParent()).getWidth() - view0.getLeft();
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "alpha", new float[]{0.0f, 1.0f}), ObjectAnimator.ofFloat(view0, "translationX", new float[]{((float)v), 0.0f})});
    }
}

