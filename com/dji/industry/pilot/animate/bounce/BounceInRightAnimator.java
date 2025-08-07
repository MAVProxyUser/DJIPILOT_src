package com.dji.industry.pilot.animate.bounce;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class BounceInRightAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "translationX", new float[]{((float)(view0.getMeasuredWidth() + view0.getWidth())), -30.0f, 10.0f, 0.0f}), ObjectAnimator.ofFloat(view0, "alpha", new float[]{0.0f, 1.0f, 1.0f, 1.0f})});
    }
}

