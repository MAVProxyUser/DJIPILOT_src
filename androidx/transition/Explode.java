package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

public class Explode extends Visibility {
    private static final TimeInterpolator aNo;
    private static final TimeInterpolator aNp;
    private static final String aNq;
    private int[] aNr;

    static {
        Explode.aNo = new DecelerateInterpolator();
        Explode.aNp = new AccelerateInterpolator();
    }

    public Explode() {
    }

    public Explode(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.aNr = new int[2];
        this.setPropagation(new CircularPropagation());
    }

    private static float Wwwwwwwwwww(float f, float f1) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    @Override  // androidx.transition.Visibility
    public Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0, int[] arr_v) {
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
}

