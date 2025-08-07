package com.dji.industry.pilot.animate;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.List;

public class DJIAnimator {
    public static final class AnimationComposer {
        private Interpolator bkC;
        private List callbacks;
        private BaseViewAnimator ctu;
        private boolean ctv;
        private float ctw;
        private float cty;
        private View ctz;
        private long delay;
        private long duration;
        private int repeatMode;
        private int repeatTimes;

        private AnimationComposer(AnimateType animateType0) {
        }

        AnimationComposer(AnimateType animateType0, com.dji.industry.pilot.animate.DJIAnimator.1 dJIAnimator$10) {
        }

        private AnimationComposer(BaseViewAnimator baseViewAnimator0) {
        }

        AnimationComposer(BaseViewAnimator baseViewAnimator0, com.dji.industry.pilot.animate.DJIAnimator.1 dJIAnimator$10) {
        }

        public AnimationComposer Illlllllllllll(long v) {
        }

        public AnimationComposer Illllllllllllll(long v) {
        }

        public AnimationComposer Kkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
        }

        public DJIAnimatorController P(View view0) {
        }

        public AnimationComposer Ssssssssss(float f) {
        }

        public AnimationComposer Sssssssssss(float f) {
            this.ctw = f;
            return this;
        }

        static View Wwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
            return dJIAnimator$AnimationComposer0.bkC;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
            return dJIAnimator$AnimationComposer0.repeatMode;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        public AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator.AnimatorListener animator$AnimatorListener0) {
        }

        public AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
        }

        public AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorCallback dJIAnimator$AnimatorCallback0) {

            class com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.4 extends EmptyAnimatorListener {
                final AnimatorCallback ctA;
                final AnimationComposer ctB;

                com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.4(AnimationComposer dJIAnimator$AnimationComposer0, AnimatorCallback dJIAnimator$AnimatorCallback0) {
                }

                @Override  // com.dji.industry.pilot.animate.DJIAnimator$EmptyAnimatorListener
                public void onAnimationRepeat(Animator animator0) {
                    this.ctA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
                }
            }

        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        public AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorCallback dJIAnimator$AnimatorCallback0) {

            class com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.3 extends EmptyAnimatorListener {
                final AnimatorCallback ctA;
                final AnimationComposer ctB;

                com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.3(AnimationComposer dJIAnimator$AnimationComposer0, AnimatorCallback dJIAnimator$AnimatorCallback0) {
                }

                @Override  // com.dji.industry.pilot.animate.DJIAnimator$EmptyAnimatorListener
                public void onAnimationCancel(Animator animator0) {
                    this.ctA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
                }
            }

        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        public AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorCallback dJIAnimator$AnimatorCallback0) {

            class com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.2 extends EmptyAnimatorListener {
                final AnimatorCallback ctA;
                final AnimationComposer ctB;

                com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.2(AnimationComposer dJIAnimator$AnimationComposer0, AnimatorCallback dJIAnimator$AnimatorCallback0) {
                }

                @Override  // com.dji.industry.pilot.animate.DJIAnimator$EmptyAnimatorListener
                public void onAnimationEnd(Animator animator0) {
                }
            }

        }

        static BaseViewAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationComposer dJIAnimator$AnimationComposer0) {
        }

        public AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorCallback dJIAnimator$AnimatorCallback0) {

            class com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.1 extends EmptyAnimatorListener {
                final AnimatorCallback ctA;
                final AnimationComposer ctB;

                com.dji.industry.pilot.animate.DJIAnimator.AnimationComposer.1(AnimationComposer dJIAnimator$AnimationComposer0, AnimatorCallback dJIAnimator$AnimatorCallback0) {
                }

                @Override  // com.dji.industry.pilot.animate.DJIAnimator$EmptyAnimatorListener
                public void onAnimationStart(Animator animator0) {
                    this.ctA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
                }
            }

        }

        public AnimationComposer jp(int v) {
        }

        public AnimationComposer jq(int v) {
        }
    }

    public interface AnimatorCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator arg1);
    }

    public static final class DJIAnimatorController {
        private BaseViewAnimator ctu;
        private View ctz;

        private DJIAnimatorController(BaseViewAnimator baseViewAnimator0, View view0) {
            this.ctz = view0;
            this.ctu = baseViewAnimator0;
        }

        DJIAnimatorController(BaseViewAnimator baseViewAnimator0, View view0, com.dji.industry.pilot.animate.DJIAnimator.1 dJIAnimator$10) {
        }

        public void aD(boolean z) {
        }

        public boolean isRunning() {
        }

        public boolean isStarted() {
        }

        public void stop() {
        }
    }

    static class EmptyAnimatorListener implements Animator.AnimatorListener {
        private EmptyAnimatorListener() {
        }

        EmptyAnimatorListener(com.dji.industry.pilot.animate.DJIAnimator.1 dJIAnimator$10) {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationCancel(Animator animator0) {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationRepeat(Animator animator0) {
        }

        @Override  // android.animation.Animator$AnimatorListener
        public void onAnimationStart(Animator animator0) {
        }
    }

    public static final int INFINITE;
    private Interpolator bkC;
    private List callbacks;
    private static final long ctr;
    private static final long cts;
    public static final float ctt;
    private BaseViewAnimator ctu;
    private boolean ctv;
    private float ctw;
    private float cty;
    private View ctz;
    private long delay;
    private long duration;
    private int repeatMode;
    private int repeatTimes;

    private DJIAnimator(AnimationComposer dJIAnimator$AnimationComposer0) {
    }

    DJIAnimator(AnimationComposer dJIAnimator$AnimationComposer0, com.dji.industry.pilot.animate.DJIAnimator.1 dJIAnimator$10) {
        this(dJIAnimator$AnimationComposer0);
    }

    private BaseViewAnimator UH() {
    }

    public static AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimateType animateType0) {
    }

    public static AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewAnimator baseViewAnimator0) {
        return new AnimationComposer(baseViewAnimator0, null);
    }

    static BaseViewAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAnimator dJIAnimator0) {
    }

    public static AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimateType animateType0) {
    }

    public static AnimationComposer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewAnimator baseViewAnimator0) {
    }

    class com.dji.industry.pilot.animate.DJIAnimator.1 {
    }

}

