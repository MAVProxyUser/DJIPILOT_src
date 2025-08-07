package com.dji.industry.pilot.animate.rotate;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class FlipRotateHalfAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "rotation", new float[]{180.0f, 0.0f})});
    }
}

