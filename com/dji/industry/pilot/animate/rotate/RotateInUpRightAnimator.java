package com.dji.industry.pilot.animate.rotate;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.dji.industry.pilot.animate.BaseViewAnimator;

public class RotateInUpRightAnimator extends BaseViewAnimator {
    @Override  // com.dji.industry.pilot.animate.BaseViewAnimator
    public void M(View view0) {
        float f = (float)(view0.getWidth() - view0.getPaddingRight());
        float f1 = (float)(view0.getHeight() - view0.getPaddingBottom());
        this.UG().playTogether(new Animator[]{ObjectAnimator.ofFloat(view0, "rotation", new float[]{-90.0f, 0.0f}), ObjectAnimator.ofFloat(view0, "alpha", new float[]{0.0f, 1.0f}), ObjectAnimator.ofFloat(view0, "pivotX", new float[]{f, f}), ObjectAnimator.ofFloat(view0, "pivotY", new float[]{f1, f1})});
    }
}

