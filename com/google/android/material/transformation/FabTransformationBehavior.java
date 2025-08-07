package com.google.android.material.transformation;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R.id;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.MotionTiming;
import com.google.android.material.animation.Positioning;
import com.google.android.material.circularreveal.CircularRevealWidget;
import java.util.ArrayList;
import java.util.List;

public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public static class FabTransformationSpec {
        public Positioning positioning;
        public MotionSpec timings;

    }

    private final int[] tmpArray;
    private final Rect tmpRect;
    private final RectF tmpRectF1;
    private final RectF tmpRectF2;

    public FabTransformationBehavior() {
    }

    public FabTransformationBehavior(Context context0, AttributeSet attributeSet0) {
    }

    private ViewGroup calculateChildContentContainer(View view0) {
        View view1 = view0.findViewById(id.mtrl_child_content_container);
        if(view1 != null) {
            return this.toViewGroupOrNull(view1);
        }
        return ((view0 instanceof TransformationChildLayout)) || ((view0 instanceof TransformationChildCard)) ? this.toViewGroupOrNull(((ViewGroup)view0).getChildAt(0)) : this.toViewGroupOrNull(view0);
    }

    private void calculateChildVisibleBoundsAtEndOfExpansion(View view0, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, MotionTiming motionTiming0, MotionTiming motionTiming1, float f, float f1, float f2, float f3, RectF rectF0) {
    }

    private float calculateRevealCenterX(View view0, View view1, Positioning positioning0) {
    }

    private float calculateRevealCenterY(View view0, View view1, Positioning positioning0) {
    }

    private float calculateTranslationX(View view0, View view1, Positioning positioning0) {
    }

    private float calculateTranslationY(View view0, View view1, Positioning positioning0) {
        RectF rectF0 = this.tmpRectF1;
        RectF rectF1 = this.tmpRectF2;
        this.calculateWindowBounds(view0, rectF0);
        this.calculateWindowBounds(view1, rectF1);
        switch(positioning0.gravity & 0x70) {
            case 16: {
                return rectF1.centerY() - rectF0.centerY() + positioning0.yAdjustment;
            }
            case 0x30: {
                return rectF1.top - rectF0.top + positioning0.yAdjustment;
            }
            case 80: {
                return rectF1.bottom - rectF0.bottom + positioning0.yAdjustment;
            }
            default: {
                return 0.0f + positioning0.yAdjustment;
            }
        }
    }

    private float calculateValueOfAnimationAtEndOfExpansion(FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, MotionTiming motionTiming0, float f, float f1) {
    }

    private void calculateWindowBounds(View view0, RectF rectF0) {
    }

    private void createChildrenFadeAnimation(View view0, View view1, boolean z, boolean z1, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, List list0, List list1) {
    }

    private void createColorAnimation(View view0, View view1, boolean z, boolean z1, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, List list0, List list1) {
    }

    private void createElevationAnimation(View view0, View view1, boolean z, boolean z1, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, List list0, List list1) {
    }

    private void createExpansionAnimation(View view0, View view1, boolean z, boolean z1, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, float f, float f1, List list0, List list1) {

        class com.google.android.material.transformation.FabTransformationBehavior.4 extends AnimatorListenerAdapter {
            final CircularRevealWidget val$circularRevealChild;

            com.google.android.material.transformation.FabTransformationBehavior.4(CircularRevealWidget circularRevealWidget0) {
                FabTransformationBehavior.this = fabTransformationBehavior0;
                this.val$circularRevealChild = circularRevealWidget0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }

    private void createIconFadeAnimation(View view0, View view1, boolean z, boolean z1, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, List list0, List list1) {

        class com.google.android.material.transformation.FabTransformationBehavior.2 implements ValueAnimator.AnimatorUpdateListener {
            final View val$child;

            com.google.android.material.transformation.FabTransformationBehavior.2(FabTransformationBehavior fabTransformationBehavior0, View view0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }


        class com.google.android.material.transformation.FabTransformationBehavior.3 extends AnimatorListenerAdapter {
            final CircularRevealWidget val$circularRevealChild;
            final Drawable val$icon;

            com.google.android.material.transformation.FabTransformationBehavior.3(FabTransformationBehavior fabTransformationBehavior0, CircularRevealWidget circularRevealWidget0, Drawable drawable0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void createPostFillRadialExpansion(View view0, long v, long v1, long v2, int v3, int v4, float f, List list0) {
    }

    private void createPreFillRadialExpansion(View view0, long v, int v1, int v2, float f, List list0) {
    }

    private void createTranslationAnimation(View view0, View view1, boolean z, boolean z1, FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0, List list0, List list1, RectF rectF0) {
    }

    private int getBackgroundTint(View view0) {
    }

    @Override  // com.google.android.material.transformation.ExpandableBehavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public void onAttachedToLayoutParams(LayoutParams coordinatorLayout$LayoutParams0) {
    }

    @Override  // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet onCreateExpandedStateChangeAnimation(View view0, View view1, boolean z, boolean z1) {
        FabTransformationSpec fabTransformationBehavior$FabTransformationSpec0 = this.onCreateMotionSpec(view1.getContext(), z);
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        if(Build.VERSION.SDK_INT >= 21) {
            this.createElevationAnimation(view0, view1, z, z1, fabTransformationBehavior$FabTransformationSpec0, arrayList0, arrayList1);
        }
        this.createTranslationAnimation(view0, view1, z, z1, fabTransformationBehavior$FabTransformationSpec0, arrayList0, arrayList1, this.tmpRectF1);
        float f = this.tmpRectF1.width();
        float f1 = this.tmpRectF1.height();
        this.createIconFadeAnimation(view0, view1, z, z1, fabTransformationBehavior$FabTransformationSpec0, arrayList0, arrayList1);
        this.createExpansionAnimation(view0, view1, z, z1, fabTransformationBehavior$FabTransformationSpec0, f, f1, arrayList0, arrayList1);
        this.createColorAnimation(view0, view1, z, z1, fabTransformationBehavior$FabTransformationSpec0, arrayList0, arrayList1);
        this.createChildrenFadeAnimation(view0, view1, z, z1, fabTransformationBehavior$FabTransformationSpec0, arrayList0, arrayList1);
        AnimatorSet animatorSet0 = new AnimatorSet();
        AnimatorSetCompat.playTogether(animatorSet0, arrayList0);
        animatorSet0.addListener(new AnimatorListenerAdapter(z, view1, view0) {
            final View val$child;
            final View val$dependency;
            final boolean val$expanded;

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        });
        int v1 = arrayList1.size();
        for(int v = 0; v < v1; ++v) {
            animatorSet0.addListener(((Animator.AnimatorListener)arrayList1.get(v)));
        }
        return animatorSet0;
    }

    protected abstract FabTransformationSpec onCreateMotionSpec(Context arg1, boolean arg2);

    private ViewGroup toViewGroupOrNull(View view0) {
    }
}

