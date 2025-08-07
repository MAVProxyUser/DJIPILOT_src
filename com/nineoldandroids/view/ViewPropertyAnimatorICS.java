package com.nineoldandroids.view;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.view.View;
import android.view.animation.Interpolator;
import com.nineoldandroids.animation.Animator.AnimatorListener;
import java.lang.ref.WeakReference;

class ViewPropertyAnimatorICS extends ViewPropertyAnimator {
    private static final long iyZ;
    private final WeakReference iza;

    ViewPropertyAnimatorICS(View view0) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Mmmmmm(long v) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Mmmmmmm(long v) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
        android.view.ViewPropertyAnimator viewPropertyAnimator0 = (android.view.ViewPropertyAnimator)this.iza.get();
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.setInterpolator(interpolator0);
        }
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorListener animator$AnimatorListener0) {

        class com.nineoldandroids.view.ViewPropertyAnimatorICS.1 implements Animator.AnimatorListener {
            final AnimatorListener izb;
            final ViewPropertyAnimatorICS izc;

            com.nineoldandroids.view.ViewPropertyAnimatorICS.1(ViewPropertyAnimatorICS viewPropertyAnimatorICS0, AnimatorListener animator$AnimatorListener0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
                this.izb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
                this.izb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            }
        }

    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bL(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bM(float f) {
        android.view.ViewPropertyAnimator viewPropertyAnimator0 = (android.view.ViewPropertyAnimator)this.iza.get();
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.xBy(f);
        }
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bN(float f) {
        android.view.ViewPropertyAnimator viewPropertyAnimator0 = (android.view.ViewPropertyAnimator)this.iza.get();
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.y(f);
        }
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bO(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bP(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bQ(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bR(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bS(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bT(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bU(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bV(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bW(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bX(float f) {
        android.view.ViewPropertyAnimator viewPropertyAnimator0 = (android.view.ViewPropertyAnimator)this.iza.get();
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.translationY(f);
        }
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bY(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bZ(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator ca(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public void cancel() {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator cb(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator cc(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator cd(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator ce(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public long getDuration() {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public long getStartDelay() {
        android.view.ViewPropertyAnimator viewPropertyAnimator0 = (android.view.ViewPropertyAnimator)this.iza.get();
        return viewPropertyAnimator0 == null ? -1L : viewPropertyAnimator0.getStartDelay();
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public void start() {
    }
}

