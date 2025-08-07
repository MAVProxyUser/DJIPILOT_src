package com.nineoldandroids.view;

import android.view.View;
import android.view.animation.Interpolator;
import com.nineoldandroids.animation.Animator.AnimatorListener;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener;
import com.nineoldandroids.animation.ValueAnimator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

class ViewPropertyAnimatorHC extends ViewPropertyAnimator {
    class AnimatorEventListener implements AnimatorListener, AnimatorUpdateListener {
        final ViewPropertyAnimatorHC iyT;

        private AnimatorEventListener(ViewPropertyAnimatorHC viewPropertyAnimatorHC0) {
        }

        AnimatorEventListener(ViewPropertyAnimatorHC viewPropertyAnimatorHC0, com.nineoldandroids.view.ViewPropertyAnimatorHC.1 viewPropertyAnimatorHC$10) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
            if(ViewPropertyAnimatorHC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iyT) != null) {
                ViewPropertyAnimatorHC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iyT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
            }
        }

        @Override  // com.nineoldandroids.animation.ValueAnimator$AnimatorUpdateListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        }
    }

    static class NameValuesHolder {
        int iyU;
        float iyV;
        float iyW;

        NameValuesHolder(int v, float f, float f1) {
        }
    }

    static class PropertyBundle {
        int iyX;
        ArrayList iyY;

        PropertyBundle(int v, ArrayList arrayList0) {
        }

        boolean cancel(int v) {
        }
    }

    private static final int ALPHA;
    private static final int Hj;
    private static final int Hk;
    private static final int Hl;
    private static final int Hm;
    private static final int Hp;
    private static final int Hq;
    private static final int Hy;
    private static final int NONE;
    private static final int Y;
    private final WeakReference YL;
    private boolean iyJ;
    private boolean iyK;
    private boolean iyL;
    private AnimatorListener iyM;
    private AnimatorEventListener iyN;
    ArrayList iyO;
    private static final int iyP;
    private static final int iyQ;
    private Runnable iyR;
    private HashMap iyS;
    private long mDuration;
    private Interpolator mInterpolator;
    private long mStartDelay;

    ViewPropertyAnimatorHC(View view0) {
        this.iyJ = false;
        this.mStartDelay = 0L;
        this.iyK = false;
        this.iyL = false;
        this.iyM = null;
        this.iyN = new AnimatorEventListener(this, null);
        this.iyO = new ArrayList();
        this.iyR = new Runnable() {
            final ViewPropertyAnimatorHC iyT;

            @Override
            public void run() {
            }
        };
        this.iyS = new HashMap();
        this.YL = new WeakReference(view0);
    }

    private float CW(int v) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Mmmmmm(long v) {
        if(v >= 0L) {
            this.iyK = true;
            this.mStartDelay = v;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + v);
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Mmmmmmm(long v) {
        if(v >= 0L) {
            this.iyJ = true;
            this.mDuration = v;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + v);
    }

    private void Www(int v, float f) {
    }

    private void Wwww(int v, float f) {
    }

    private void Wwwww(int v, float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1) {
    }

    static WeakReference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorHC viewPropertyAnimatorHC0) {
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorHC viewPropertyAnimatorHC0) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorListener animator$AnimatorListener0) {
    }

    static AnimatorListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorHC viewPropertyAnimatorHC0) {
    }

    static AnimatorListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorHC viewPropertyAnimatorHC0, AnimatorListener animator$AnimatorListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorHC viewPropertyAnimatorHC0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorHC viewPropertyAnimatorHC0, int v, float f) {
        viewPropertyAnimatorHC0.Www(v, f);
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bL(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bM(float f) {
        this.Wwww(0x80, f);
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bN(float f) {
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
        this.Wwwww(2, f);
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bY(float f) {
        this.Wwww(2, f);
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bZ(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator ca(float f) {
        this.Wwww(4, f);
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public void cancel() {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator cb(float f) {
        this.Wwwww(8, f);
        return this;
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
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public void start() {
    }

    private void startAnimation() {
    }
}

