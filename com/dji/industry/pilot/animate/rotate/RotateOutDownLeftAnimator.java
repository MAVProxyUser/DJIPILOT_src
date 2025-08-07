package com.dji.industry.pilot.animate.rotate;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class RotateOutDownLeftAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        float f = (float)view0.getPaddingLeft();
        float f1 = (float)(view0.getHeight() - view0.getPaddingBottom());
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "alpha", new float[]{1.0f, 0.0f}), ObjectAnimator.ofFloat(view0, "rotation", new float[]{0.0f, 90.0f}), ObjectAnimator.ofFloat(view0, "pivotX", new float[]{f, f}), ObjectAnimator.ofFloat(view0, "pivotY", new float[]{f1, f1})});
    }
}

