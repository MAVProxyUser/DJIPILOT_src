package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.View;

class TranslationAnimationCreator {
    static class TransitionPositionListener extends AnimatorListenerAdapter {
        private final View aPD;
        private final View aPE;
        private final int aPF;
        private final int aPG;
        private int[] aPH;
        private float aPI;
        private float aPJ;
        private final float aPK;
        private final float aPL;

        TransitionPositionListener(View view0, View view1, int v, int v1, float f, float f1) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationCancel(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
            this.aPE.setTranslationX(this.aPK);
            this.aPE.setTranslationY(this.aPL);
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationPause(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationResume(Animator animator0) {
        }
    }

    static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, TransitionValues transitionValues0, int v, int v1, float f, float f1, float f2, float f3, TimeInterpolator timeInterpolator0) {
    }
}

