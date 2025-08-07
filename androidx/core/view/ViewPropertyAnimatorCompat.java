package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.os.Build.VERSION;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

public final class ViewPropertyAnimatorCompat {
    static class ViewPropertyAnimatorListenerApi14 implements ViewPropertyAnimatorListener {
        ViewPropertyAnimatorCompat YT;
        boolean YU;

        ViewPropertyAnimatorListenerApi14(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            ViewPropertyAnimatorListener viewPropertyAnimatorListener0 = null;
            if(this.YT.YN > -1) {
                view0.setLayerType(this.YT.YN, null);
                this.YT.YN = -1;
            }
            if(Build.VERSION.SDK_INT >= 16 || !this.YU) {
                if(this.YT.mEndAction != null) {
                    Runnable runnable0 = this.YT.mEndAction;
                    this.YT.mEndAction = null;
                    runnable0.run();
                }
                Object object0 = view0.getTag(0x7E000000);
                if((object0 instanceof ViewPropertyAnimatorListener)) {
                    viewPropertyAnimatorListener0 = (ViewPropertyAnimatorListener)object0;
                }
                if(viewPropertyAnimatorListener0 != null) {
                    viewPropertyAnimatorListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(view0);
                }
                this.YU = true;
            }
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            this.YU = false;
            ViewPropertyAnimatorListener viewPropertyAnimatorListener0 = null;
            if(this.YT.YN > -1) {
                view0.setLayerType(2, null);
            }
            if(this.YT.YM != null) {
                Runnable runnable0 = this.YT.YM;
                this.YT.YM = null;
                runnable0.run();
            }
            Object object0 = view0.getTag(0x7E000000);
            if((object0 instanceof ViewPropertyAnimatorListener)) {
                viewPropertyAnimatorListener0 = (ViewPropertyAnimatorListener)object0;
            }
            if(viewPropertyAnimatorListener0 != null) {
                viewPropertyAnimatorListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(view0);
            }
        }
    }

    private WeakReference YL;
    Runnable YM;
    int YN;
    static final int YO;
    Runnable mEndAction;

    ViewPropertyAnimatorCompat(View view0) {
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkk(float f) {
        View view0 = (View)this.YL.get();
        if(view0 != null && Build.VERSION.SDK_INT >= 21) {
            view0.animate().zBy(f);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkkk(float f) {
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkkkk(float f) {
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkkkkk(float f) {
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkkkkkk(float f) {
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkkkkkkk(float f) {
    }

    public ViewPropertyAnimatorCompat Kkkkkkkkkkkkkkkkkkkkkkkkkk(float f) {
    }

    public ViewPropertyAnimatorCompat Www(float f) {
    }

    public ViewPropertyAnimatorCompat Wwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwww(float f) {
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            view0.animate().rotationY(f);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwww(float f) {
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            view0.animate().translationX(f);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwww(long v) {
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            view0.animate().setStartDelay(v);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwww(long v) {
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            view0.animate().setDuration(v);
        }
        return this;
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwww(float f) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorListener viewPropertyAnimatorListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewPropertyAnimatorListener viewPropertyAnimatorListener0) {
        if(viewPropertyAnimatorListener0 != null) {
            view0.animate().setListener(new AnimatorListenerAdapter(viewPropertyAnimatorListener0, view0) {
                final ViewPropertyAnimatorListener YP;
                final View YQ;
                final ViewPropertyAnimatorCompat YR;

                {
                    ViewPropertyAnimatorCompat.this = viewPropertyAnimatorCompat0;
                    this.YP = viewPropertyAnimatorListener0;
                    this.YQ = view0;
                    super();
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationCancel(Animator animator0) {
                    this.YP.Wwwwwwwwwwwwwwwwwwwww(this.YQ);
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                    this.YP.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.YQ);
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationStart(Animator animator0) {
                }
            });
            return;
        }
        view0.animate().setListener(null);
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener0) {

        class androidx.core.view.ViewPropertyAnimatorCompat.2 implements ValueAnimator.AnimatorUpdateListener {
            final View YQ;
            final ViewPropertyAnimatorCompat YR;
            final ViewPropertyAnimatorUpdateListener YS;

            androidx.core.view.ViewPropertyAnimatorCompat.2(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0, ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener0, View view0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    public void cancel() {
    }

    public long getDuration() {
        View view0 = (View)this.YL.get();
        return view0 == null ? 0L : view0.animate().getDuration();
    }

    public Interpolator getInterpolator() {
    }

    public long getStartDelay() {
    }

    public ViewPropertyAnimatorCompat hz() {
    }

    public void start() {
    }
}

