package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public class Fade extends Visibility {
    static class FadeAnimatorListener extends AnimatorListenerAdapter {
        private boolean aNu;
        private final View mView;

        FadeAnimatorListener(View view0) {
            this.aNu = false;
            this.mView = view0;
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }
    }

    public static final int IN;
    private static final String LOG_TAG;
    public static final int OUT;
    private static final String aNs;

    public Fade() {
    }

    public Fade(int v) {
    }

    public Fade(Context context0, AttributeSet attributeSet0) {
    }

    private Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1) {

        class androidx.transition.Fade.1 extends TransitionListenerAdapter {
            final View YQ;
            final Fade aNt;

            androidx.transition.Fade.1(Fade fade0, View view0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        }

    }

    @Override  // androidx.transition.Visibility
    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionValues transitionValues0, float f) {
    }

    @Override  // androidx.transition.Visibility
    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    @Override  // androidx.transition.Visibility
    public void captureStartValues(TransitionValues transitionValues0) {
    }
}

