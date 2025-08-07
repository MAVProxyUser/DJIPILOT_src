package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import org.xmlpull.v1.XmlPullParser;

public class ChangeTransform extends Transition {
    static class GhostListener extends TransitionListenerAdapter {
        private GhostViewImpl aNf;
        private View mView;

        GhostListener(View view0, GhostViewImpl ghostViewImpl0) {
            this.mView = view0;
            this.aNf = ghostViewImpl0;
        }

        @Override  // androidx.transition.TransitionListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // androidx.transition.TransitionListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
        }

        @Override  // androidx.transition.TransitionListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            transition0.removeListener(this);
            GhostViewUtils.tooSimple(this.mView);
            this.mView.setTag(id.transition_transform, null);
            this.mView.setTag(id.parent_matrix, null);
        }
    }

    static class PathAnimatorMatrix {
        private float aNg;
        private float aNh;
        private final float[] apX;
        private final Matrix mMatrix;
        private final View mView;

        PathAnimatorMatrix(View view0, float[] arr_f) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
        }

        Matrix getMatrix() {
        }

        private void qw() {
            this.apX[2] = this.aNg;
            this.apX[5] = this.aNh;
            this.mMatrix.setValues(this.apX);
            ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mView, this.mMatrix);
        }

        void setValues(float[] arr_f) {
        }
    }

    static class Transforms {
        final float aNg;
        final float aNh;
        final float aNi;
        final float aNj;
        final float aNk;
        final float aNl;
        final float aNm;
        final float mScaleX;

        Transforms(View view0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.aNg == 0.0f ? 0 : Float.floatToIntBits(this.aNg);
            int v2 = this.aNh == 0.0f ? 0 : Float.floatToIntBits(this.aNh);
            int v3 = this.aNi == 0.0f ? 0 : Float.floatToIntBits(this.aNi);
            int v4 = this.mScaleX == 0.0f ? 0 : Float.floatToIntBits(this.mScaleX);
            int v5 = this.aNj == 0.0f ? 0 : Float.floatToIntBits(this.aNj);
            int v6 = this.aNk == 0.0f ? 0 : Float.floatToIntBits(this.aNk);
            int v7 = this.aNl == 0.0f ? 0 : Float.floatToIntBits(this.aNl);
            float f = this.aNm;
            if(f != 0.0f) {
                v = Float.floatToIntBits(f);
            }
            return ((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v;
        }

        public void tooYoung(View view0) {
        }
    }

    private Matrix Pr;
    private static final String aML;
    private static final String aMS;
    private static final String aMT;
    private static final String aMU;
    private static final String aMV;
    private static final Property aMW;
    private static final Property aMX;
    private static final boolean aMY;
    boolean aMZ;
    private static final String aMg;
    private static final String[] aMj;
    private boolean aMs;

    static {
    }

    public ChangeTransform() {
    }

    public ChangeTransform(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.aMZ = true;
        this.aMs = true;
        this.Pr = new Matrix();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, Styleable.aOr);
        XmlPullParser xmlPullParser0 = (XmlPullParser)attributeSet0;
        this.aMZ = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "reparentWithOverlay", 1, true);
        this.aMs = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "reparent", 0, true);
        typedArray0.recycle();
    }

    static void Mm(View view0) {
    }

    private ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionValues transitionValues0, TransitionValues transitionValues1, boolean z) {

        class androidx.transition.ChangeTransform.3 extends AnimatorListenerAdapter {
            private Matrix Pr;
            private boolean Tg;
            final View YQ;
            final boolean aNa;
            final Matrix aNb;
            final Transforms aNc;
            final PathAnimatorMatrix aNd;
            final ChangeTransform aNe;

            androidx.transition.ChangeTransform.3(boolean z, Matrix matrix0, View view0, Transforms changeTransform$Transforms0, PathAnimatorMatrix changeTransform$PathAnimatorMatrix0) {
                ChangeTransform.this = changeTransform0;
                this.aNa = z;
                this.aNb = matrix0;
                this.YQ = view0;
                this.aNc = changeTransform$Transforms0;
                this.aNd = changeTransform$PathAnimatorMatrix0;
                super();
                this.Pr = new Matrix();
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
                this.Tg = true;
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationPause(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationResume(Animator animator0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
        view0.setTranslationX(f);
        view0.setTranslationY(f1);
        ViewCompat.Wwwwwwwwwwwwwwwwwwww(view0, f2);
        view0.setScaleX(f3);
        view0.setScaleY(f4);
        view0.setRotationX(f5);
        view0.setRotationY(f6);
        view0.setRotation(f7);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, ViewGroup viewGroup1) {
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
    }

    public boolean getReparent() {
    }

    public boolean getReparentWithOverlay() {
    }

    @Override  // androidx.transition.Transition
    public String[] getTransitionProperties() {
    }

    public void setReparent(boolean z) {
    }

    public void setReparentWithOverlay(boolean z) {
    }

    final class androidx.transition.ChangeTransform.1 extends Property {
        androidx.transition.ChangeTransform.1(Class class0, String s) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathAnimatorMatrix changeTransform$PathAnimatorMatrix0, float[] arr_f) {
            changeTransform$PathAnimatorMatrix0.setValues(arr_f);
        }

        public float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathAnimatorMatrix changeTransform$PathAnimatorMatrix0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PathAnimatorMatrix)object0));
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
        }
    }


    final class androidx.transition.ChangeTransform.2 extends Property {
        androidx.transition.ChangeTransform.2(Class class0, String s) {
            super(class0, s);
        }

        public PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathAnimatorMatrix changeTransform$PathAnimatorMatrix0) {
            return null;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathAnimatorMatrix changeTransform$PathAnimatorMatrix0, PointF pointF0) {
            changeTransform$PathAnimatorMatrix0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(pointF0);
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
        }
    }

}

