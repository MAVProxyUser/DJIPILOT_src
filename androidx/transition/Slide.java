package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public class Slide extends Visibility {
    interface CalculateSlide {
        float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup arg1, View arg2);

        float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup arg1, View arg2);
    }

    static abstract class CalculateSlideHorizontal implements CalculateSlide {
        private CalculateSlideHorizontal() {
        }

        CalculateSlideHorizontal(androidx.transition.Slide.1 slide$10) {
        }

        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
            return view0.getTranslationY();
        }
    }

    static abstract class CalculateSlideVertical implements CalculateSlide {
        private CalculateSlideVertical() {
        }

        CalculateSlideVertical(androidx.transition.Slide.1 slide$10) {
        }

        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        }
    }

    public @interface GravityFlag {
    }

    private static final TimeInterpolator aNo;
    private static final TimeInterpolator aNp;
    private static final String aOc;
    private CalculateSlide aOd;
    private int aOe;
    private static final CalculateSlide aOf;
    private static final CalculateSlide aOg;
    private static final CalculateSlide aOh;
    private static final CalculateSlide aOi;
    private static final CalculateSlide aOj;
    private static final CalculateSlide aOk;

    static {
    }

    public Slide() {
    }

    public Slide(int v) {
    }

    public Slide(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.transition.Visibility
    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    @Override  // androidx.transition.Visibility
    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    @Override  // androidx.transition.Visibility
    public void captureEndValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Visibility
    public void captureStartValues(TransitionValues transitionValues0) {
    }

    private void captureValues(TransitionValues transitionValues0) {
    }

    public int getSlideEdge() {
    }

    public void setSlideEdge(int v) {
    }

    final class androidx.transition.Slide.1 extends CalculateSlideHorizontal {
        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
            return view0.getTranslationX() - ((float)viewGroup0.getWidth());
        }
    }


    final class androidx.transition.Slide.2 extends CalculateSlideHorizontal {
        androidx.transition.Slide.2() {
            super(null);
        }

        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        }
    }


    final class androidx.transition.Slide.3 extends CalculateSlideVertical {
        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        }
    }


    final class androidx.transition.Slide.4 extends CalculateSlideHorizontal {
        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        }
    }


    final class androidx.transition.Slide.5 extends CalculateSlideHorizontal {
        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        }
    }


    final class androidx.transition.Slide.6 extends CalculateSlideVertical {
        @Override  // androidx.transition.Slide$CalculateSlide
        public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        }
    }

}

