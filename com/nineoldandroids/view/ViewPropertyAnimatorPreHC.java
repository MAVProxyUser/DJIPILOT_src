package com.nineoldandroids.view;

import android.view.View;
import android.view.animation.Interpolator;
import com.nineoldandroids.animation.Animator.AnimatorListener;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener;
import com.nineoldandroids.animation.ValueAnimator;
import com.nineoldandroids.view.animation.AnimatorProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

class ViewPropertyAnimatorPreHC extends ViewPropertyAnimator {
    class AnimatorEventListener implements AnimatorListener, AnimatorUpdateListener {
        final ViewPropertyAnimatorPreHC izf;

        private AnimatorEventListener(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0) {
        }

        AnimatorEventListener(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0, com.nineoldandroids.view.ViewPropertyAnimatorPreHC.1 viewPropertyAnimatorPreHC$10) {
        }

        @Override  // com.nineoldandroids.animation.Animator$AnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
            if(ViewPropertyAnimatorPreHC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izf) != null) {
                ViewPropertyAnimatorPreHC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izf).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
            }
        }

        @Override  // com.nineoldandroids.animation.ValueAnimator$AnimatorUpdateListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
            float f = valueAnimator0.getAnimatedFraction();
            PropertyBundle viewPropertyAnimatorPreHC$PropertyBundle0 = (PropertyBundle)ViewPropertyAnimatorPreHC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izf).get(valueAnimator0);
            if((viewPropertyAnimatorPreHC$PropertyBundle0.iyX & 0x1FF) != 0) {
                View view0 = (View)this.izf.YL.get();
                if(view0 != null) {
                    view0.invalidate();
                }
            }
            ArrayList arrayList0 = viewPropertyAnimatorPreHC$PropertyBundle0.iyY;
            if(arrayList0 != null) {
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    NameValuesHolder viewPropertyAnimatorPreHC$NameValuesHolder0 = (NameValuesHolder)arrayList0.get(v1);
                    ViewPropertyAnimatorPreHC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izf, viewPropertyAnimatorPreHC$NameValuesHolder0.iyU, viewPropertyAnimatorPreHC$NameValuesHolder0.iyV + viewPropertyAnimatorPreHC$NameValuesHolder0.iyW * f);
                }
            }
            View view1 = (View)this.izf.YL.get();
            if(view1 != null) {
                view1.invalidate();
            }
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
    ArrayList iyO;
    private static final int iyP;
    private static final int iyQ;
    private Runnable iyR;
    private HashMap iyS;
    private final AnimatorProxy izd;
    private AnimatorEventListener ize;
    private long mDuration;
    private Interpolator mInterpolator;
    private long mStartDelay;

    ViewPropertyAnimatorPreHC(View view0) {
    }

    private float CW(int v) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Mmmmmm(long v) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Mmmmmmm(long v) {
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
        if(this.iyS.size() > 0) {
            Animator animator0 = null;
            for(Object object0: this.iyS.keySet()) {
                Animator animator1 = (Animator)object0;
                PropertyBundle viewPropertyAnimatorPreHC$PropertyBundle0 = (PropertyBundle)this.iyS.get(animator1);
                if(!viewPropertyAnimatorPreHC$PropertyBundle0.cancel(v) || viewPropertyAnimatorPreHC$PropertyBundle0.iyX != 0) {
                    continue;
                }
                animator0 = animator1;
                break;
            }
            if(animator0 != null) {
                animator0.cancel();
            }
        }
        NameValuesHolder viewPropertyAnimatorPreHC$NameValuesHolder0 = new NameValuesHolder(v, f, f1);
        this.iyO.add(viewPropertyAnimatorPreHC$NameValuesHolder0);
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            view0.removeCallbacks(this.iyR);
            view0.post(this.iyR);
        }
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatorListener animator$AnimatorListener0) {
    }

    static AnimatorListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0) {
    }

    static AnimatorListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0, AnimatorListener animator$AnimatorListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0, int v, float f) {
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
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator bZ(float f) {
        this.Wwwww(4, f);
        return this;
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
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator cc(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator cd(float f) {
        this.Wwwww(0x200, f);
        return this;
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public ViewPropertyAnimator ce(float f) {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public long getDuration() {
        return this.iyJ ? this.mDuration : new ValueAnimator().getDuration();
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public long getStartDelay() {
    }

    @Override  // com.nineoldandroids.view.ViewPropertyAnimator
    public void start() {
        this.startAnimation();
    }

    private void startAnimation() {
        ValueAnimator valueAnimator0 = ValueAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwww(new float[]{1.0f});
        ArrayList arrayList0 = (ArrayList)this.iyO.clone();
        this.iyO.clear();
        int v1 = arrayList0.size();
        int v2 = 0;
        for(int v = 0; v < v1; ++v) {
            v2 |= ((NameValuesHolder)arrayList0.get(v)).iyU;
        }
        this.iyS.put(valueAnimator0, new PropertyBundle(v2, arrayList0));
        valueAnimator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ize);
        valueAnimator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ize);
        if(this.iyK) {
            valueAnimator0.setStartDelay(this.mStartDelay);
        }
        if(this.iyJ) {
            valueAnimator0.Mmmmmmmmmm(this.mDuration);
        }
        if(this.iyL) {
            valueAnimator0.setInterpolator(this.mInterpolator);
        }
        valueAnimator0.start();
    }

    class com.nineoldandroids.view.ViewPropertyAnimatorPreHC.1 implements Runnable {
        final ViewPropertyAnimatorPreHC izf;

        com.nineoldandroids.view.ViewPropertyAnimatorPreHC.1(ViewPropertyAnimatorPreHC viewPropertyAnimatorPreHC0) {
        }

        @Override
        public void run() {
        }
    }

}

