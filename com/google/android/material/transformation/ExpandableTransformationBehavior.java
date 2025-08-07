package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    private AnimatorSet currentAnimation;

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context0, AttributeSet attributeSet0) {
    }

    static AnimatorSet access$002(ExpandableTransformationBehavior expandableTransformationBehavior0, AnimatorSet animatorSet0) {
    }

    protected abstract AnimatorSet onCreateExpandedStateChangeAnimation(View arg1, View arg2, boolean arg3, boolean arg4);

    @Override  // com.google.android.material.transformation.ExpandableBehavior
    protected boolean onExpandedStateChange(View view0, View view1, boolean z, boolean z1) {

        class com.google.android.material.transformation.ExpandableTransformationBehavior.1 extends AnimatorListenerAdapter {
            com.google.android.material.transformation.ExpandableTransformationBehavior.1(ExpandableTransformationBehavior expandableTransformationBehavior0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }
}

