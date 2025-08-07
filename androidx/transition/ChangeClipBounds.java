package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public class ChangeClipBounds extends Transition {
    private static final String aMe;
    private static final String aMf;
    private static final String[] aMj;

    static {
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    @Override  // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues0) {
    }

    private void captureValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup0, TransitionValues transitionValues0, TransitionValues transitionValues1) {

        class androidx.transition.ChangeClipBounds.1 extends AnimatorListenerAdapter {
            final View aMJ;
            final ChangeClipBounds aMK;

            androidx.transition.ChangeClipBounds.1(ChangeClipBounds changeClipBounds0, View view0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }

    @Override  // androidx.transition.Transition
    public String[] getTransitionProperties() {
    }
}

