package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

public class ChangeBounds extends Transition {
    static class ViewBounds {
        private int aMF;
        private int aMG;
        private int aMH;
        private int aMI;
        private View mView;
        private int pX;
        private int pY;

        ViewBounds(View view0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
        }

        private void qv() {
        }
    }

    private static final String aMe;
    private static final String aMf;
    private static final String aMg;
    private static final String aMh;
    private static final String aMi;
    private static final String[] aMj;
    private static final Property aMk;
    private static final Property aMl;
    private static final Property aMm;
    private static final Property aMn;
    private static final Property aMo;
    private static final Property aMp;
    private int[] aMq;
    private boolean aMr;
    private boolean aMs;
    private static RectEvaluator aMt;

    static {
        ChangeBounds.aMj = new String[]{"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
        ChangeBounds.aMk = new Property(PointF.class, "boundsOrigin") {
            private Rect aCd;

            public PointF Wwwwww(Drawable drawable0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, PointF pointF0) {
            }

            @Override  // android.util.Property
            public Object get(Object object0) {
            }

            @Override  // android.util.Property
            public void set(Object object0, Object object1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Drawable)object0), ((PointF)object1));
            }
        };
        ChangeBounds.aMl = new Property(PointF.class, "topLeft") {
            {
                super(class0, s);
            }

            public PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewBounds changeBounds$ViewBounds0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewBounds changeBounds$ViewBounds0, PointF pointF0) {
            }

            @Override  // android.util.Property
            public Object get(Object object0) {
            }

            @Override  // android.util.Property
            public void set(Object object0, Object object1) {
            }
        };
        ChangeBounds.aMm = new Property(PointF.class, "bottomRight") {
            public PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewBounds changeBounds$ViewBounds0) {
                return null;
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewBounds changeBounds$ViewBounds0, PointF pointF0) {
            }

            @Override  // android.util.Property
            public Object get(Object object0) {
            }

            @Override  // android.util.Property
            public void set(Object object0, Object object1) {
            }
        };
        ChangeBounds.aMn = new Property(PointF.class, "bottomRight") {
            public PointF Mmm(View view0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, PointF pointF0) {
            }

            @Override  // android.util.Property
            public Object get(Object object0) {
            }

            @Override  // android.util.Property
            public void set(Object object0, Object object1) {
            }
        };
        ChangeBounds.aMo = new Property(PointF.class, "topLeft") {
            public PointF Mmm(View view0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, PointF pointF0) {
            }

            @Override  // android.util.Property
            public Object get(Object object0) {
            }

            @Override  // android.util.Property
            public void set(Object object0, Object object1) {
            }
        };
        ChangeBounds.aMp = new Property(PointF.class, "position") {
            public PointF Mmm(View view0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, PointF pointF0) {
            }

            @Override  // android.util.Property
            public Object get(Object object0) {
            }

            @Override  // android.util.Property
            public void set(Object object0, Object object1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)object0), ((PointF)object1));
            }
        };
        ChangeBounds.aMt = new RectEvaluator();
    }

    public ChangeBounds() {
        this.aMq = new int[2];
        this.aMr = false;
        this.aMs = false;
    }

    public ChangeBounds(Context context0, AttributeSet attributeSet0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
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

        class androidx.transition.ChangeBounds.10 extends AnimatorListenerAdapter {
            final View YQ;
            final ViewGroup aMu;
            final BitmapDrawable aMv;
            final float aMw;
            final ChangeBounds aMx;

            androidx.transition.ChangeBounds.10(ChangeBounds changeBounds0, ViewGroup viewGroup0, BitmapDrawable bitmapDrawable0, View view0, float f) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }


        class androidx.transition.ChangeBounds.7 extends AnimatorListenerAdapter {
            final ChangeBounds aMx;
            final ViewBounds aMy;
            private ViewBounds mViewBounds;

            androidx.transition.ChangeBounds.7(ViewBounds changeBounds$ViewBounds0) {
                ChangeBounds.this = changeBounds0;
                this.aMy = changeBounds$ViewBounds0;
                super();
                this.mViewBounds = this.aMy;
            }
        }


        class androidx.transition.ChangeBounds.8 extends AnimatorListenerAdapter {
            private boolean Tg;
            final View YQ;
            final int aMA;
            final int aMB;
            final int aMC;
            final int aMD;
            final ChangeBounds aMx;
            final Rect aMz;

            androidx.transition.ChangeBounds.8(ChangeBounds changeBounds0, View view0, Rect rect0, int v, int v1, int v2, int v3) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }


        class androidx.transition.ChangeBounds.9 extends TransitionListenerAdapter {
            final ViewGroup aME;
            final ChangeBounds aMx;
            boolean jC;

            androidx.transition.ChangeBounds.9(ViewGroup viewGroup0) {
                ChangeBounds.this = changeBounds0;
                this.aME = viewGroup0;
                this.jC = false;
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                ViewGroupUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aME, false);
                this.jC = true;
            }
        }

    }

    public boolean getResizeClip() {
    }

    @Override  // androidx.transition.Transition
    public String[] getTransitionProperties() {
    }

    public void setResizeClip(boolean z) {
    }
}

