package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser.PathDataNode;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimatorInflaterCompat {
    static class PathDataEvaluator implements TypeEvaluator {
        private PathDataNode[] aSG;

        PathDataEvaluator() {
        }

        PathDataEvaluator(PathDataNode[] arr_pathParser$PathDataNode) {
        }

        public PathDataNode[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, PathDataNode[] arr_pathParser$PathDataNode, PathDataNode[] arr_pathParser$PathDataNode1) {
        }

        @Override  // android.animation.TypeEvaluator
        public Object evaluate(float f, Object object0, Object object1) {
        }
    }

    private static final String TAG;
    private static final int aSA;
    private static final int aSB;
    private static final int aSC;
    private static final int aSD;
    private static final int aSE;
    private static final boolean aSF;
    private static final int aSy;
    private static final int aSz;

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, XmlPullParser xmlPullParser0) {
    }

    public static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, int v) throws Resources.NotFoundException {
    }

    public static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, int v, float f) throws Resources.NotFoundException {
    }

    private static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0, float f) throws XmlPullParserException, IOException {
    }

    private static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, AnimatorSet animatorSet0, int v, float f) throws XmlPullParserException, IOException {
    }

    private static Keyframe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe keyframe0, float f) {
    }

    private static Keyframe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, int v, XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
    }

    private static ObjectAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, float f, XmlPullParser xmlPullParser0) throws Resources.NotFoundException {
    }

    private static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0, String s, int v) throws XmlPullParserException, IOException {
    }

    private static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v, int v1, int v2, String s) {
    }

    private static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, ValueAnimator valueAnimator0, float f, XmlPullParser xmlPullParser0) throws Resources.NotFoundException {
        TypedArray typedArray0 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, resources$Theme0, attributeSet0, AndroidResources.aRB);
        TypedArray typedArray1 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, resources$Theme0, attributeSet0, AndroidResources.aRW);
        if(valueAnimator0 == null) {
            valueAnimator0 = new ValueAnimator();
        }
        AnimatorInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(valueAnimator0, typedArray0, typedArray1, f, xmlPullParser0);
        int v = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "interpolator", 0, 0);
        if(v > 0) {
            valueAnimator0.setInterpolator(AnimationUtilsCompat.loadInterpolator(context0, v));
        }
        typedArray0.recycle();
        if(typedArray1 != null) {
            typedArray1.recycle();
        }
        return valueAnimator0;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0, TypedArray typedArray0, int v, float f, XmlPullParser xmlPullParser0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0, TypedArray typedArray0, TypedArray typedArray1, float f, XmlPullParser xmlPullParser0) {
        long v = (long)TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "duration", 1, 300);
        long v1 = (long)TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "startOffset", 2, 0);
        int v2 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "valueType", 7, 4);
        if((TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, "valueFrom")) && (TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0, "valueTo"))) {
            if(v2 == 4) {
                v2 = AnimatorInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolder0 = AnimatorInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, v2, 5, 6, "");
            if(propertyValuesHolder0 != null) {
                valueAnimator0.setValues(new PropertyValuesHolder[]{propertyValuesHolder0});
            }
        }
        valueAnimator0.setDuration(v);
        valueAnimator0.setStartDelay(v1);
        valueAnimator0.setRepeatCount(TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "repeatCount", 3, 0));
        valueAnimator0.setRepeatMode(TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "repeatMode", 4, 1));
        if(typedArray1 != null) {
            AnimatorInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(valueAnimator0, typedArray1, v2, f, xmlPullParser0);
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0, ObjectAnimator objectAnimator0, float f, String s, String s1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe[] arr_keyframe, float f, int v, int v1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, String s) {
    }

    private static PropertyValuesHolder[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0) throws XmlPullParserException, IOException {
    }

    private static boolean cq(int v) {
    }

    public static Animator loadAnimator(Context context0, int v) throws Resources.NotFoundException {
    }
}

