package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

public class ChangeImageTransform extends Transition {
    private static final String aML;
    private static final TypeEvaluator aMM;
    private static final Property aMN;
    private static final String aMe;
    private static final String[] aMj;

    static {
    }

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context0, AttributeSet attributeSet0) {
    }

    private static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, Matrix matrix0, Matrix matrix1) {
    }

    @Override  // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues0) {
    }

    @Override  // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues0) {
        this.captureValues(transitionValues0);
    }

    private void captureValues(TransitionValues transitionValues0) {
        View view0 = transitionValues0.view;
        if(((view0 instanceof ImageView)) && view0.getVisibility() == 0) {
            if(((ImageView)view0).getDrawable() == null) {
                return;
            }
            Rect rect0 = new Rect(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom());
            transitionValues0.values.put("android:changeImageTransform:bounds", rect0);
            Matrix matrix0 = ChangeImageTransform.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ImageView)view0));
            transitionValues0.values.put("android:changeImageTransform:matrix", matrix0);
        }
    }

    @Override  // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    @Override  // androidx.transition.Transition
    public String[] getTransitionProperties() {
    }

    final class androidx.transition.ChangeImageTransform.1 implements TypeEvaluator {
        public Matrix evaluate(float f, Matrix matrix0, Matrix matrix1) {
            return null;
        }

        @Override  // android.animation.TypeEvaluator
        public Object evaluate(float f, Object object0, Object object1) {
        }
    }


    final class androidx.transition.ChangeImageTransform.2 extends Property {
        androidx.transition.ChangeImageTransform.2(Class class0, String s) {
        }

        public Matrix get(ImageView imageView0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
        }

        public void set(ImageView imageView0, Matrix matrix0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
        }
    }


    class androidx.transition.ChangeImageTransform.3 {
        static final int[] aMO;

        static {
        }
    }

}

