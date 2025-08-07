package com.nineoldandroids.animation;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimatorInflater {
    private static final int aSA;
    private static final int aSy;
    private static final int[] iwD;
    private static final int iwE;
    private static final int[] iwF;
    private static final int iwG;
    private static final int[] iwH;
    private static final int iwI;
    private static final int iwJ;
    private static final int iwK;
    private static final int iwL;
    private static final int iwM;
    private static final int iwN;
    private static final int iwO;
    private static final int iwP;

    static {
    }

    public static Animator Illlllllllllllllllllllllll(Context context0, int v) throws Resources.NotFoundException {
    }

    private static ObjectAnimator Wwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) throws Resources.NotFoundException {
    }

    private static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
    }

    private static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, AnimatorSet animatorSet0, int v) throws XmlPullParserException, IOException {
    }

    private static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, ValueAnimator valueAnimator0) throws Resources.NotFoundException {
        int v10;
        int v9;
        int v8;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, AnimatorInflater.iwH);
        long v = (long)typedArray0.getInt(1, 0);
        long v1 = (long)typedArray0.getInt(2, 0);
        int v2 = typedArray0.getInt(7, 0);
        ValueAnimator valueAnimator1 = valueAnimator0 == null ? new ValueAnimator() : valueAnimator0;
        int v3 = v2 == 0 ? 1 : 0;
        TypedValue typedValue0 = typedArray0.peekValue(5);
        int v4 = typedValue0 == null ? 0 : 1;
        int v5 = v4 == 0 ? 0 : typedValue0.type;
        TypedValue typedValue1 = typedArray0.peekValue(6);
        int v6 = typedValue1 == null ? 0 : 1;
        int v7 = v6 == 0 ? 0 : typedValue1.type;
        if(v4 != 0 && v5 >= 28 && v5 <= 0x1F || v6 != 0 && v7 >= 28 && v7 <= 0x1F) {
            valueAnimator1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ArgbEvaluator());
            v3 = 0;
        }
        if(v3 == 0) {
            if(v4 != 0) {
                if(v5 == 5) {
                    v8 = (int)typedArray0.getDimension(5, 0.0f);
                }
                else {
                    v8 = v5 < 28 || v5 > 0x1F ? typedArray0.getInt(5, 0) : typedArray0.getColor(5, 0);
                }
                if(v6 == 0) {
                    valueAnimator1.setIntValues(new int[]{v8});
                }
                else {
                    if(v7 == 5) {
                        v9 = (int)typedArray0.getDimension(6, 0.0f);
                    }
                    else {
                        v9 = v7 < 28 || v7 > 0x1F ? typedArray0.getInt(6, 0) : typedArray0.getColor(6, 0);
                    }
                    valueAnimator1.setIntValues(new int[]{v8, v9});
                }
            }
            else if(v6 != 0) {
                if(v7 == 5) {
                    v10 = (int)typedArray0.getDimension(6, 0.0f);
                }
                else {
                    v10 = v7 < 28 || v7 > 0x1F ? typedArray0.getInt(6, 0) : typedArray0.getColor(6, 0);
                }
                valueAnimator1.setIntValues(new int[]{v10});
            }
        }
        else if(v4 != 0) {
            float f = v5 == 5 ? typedArray0.getDimension(5, 0.0f) : typedArray0.getFloat(5, 0.0f);
            if(v6 == 0) {
                valueAnimator1.setFloatValues(new float[]{f});
            }
            else {
                valueAnimator1.setFloatValues(new float[]{f, (v7 == 5 ? typedArray0.getDimension(6, 0.0f) : typedArray0.getFloat(6, 0.0f))});
            }
        }
        else {
            valueAnimator1.setFloatValues(new float[]{(v7 == 5 ? typedArray0.getDimension(6, 0.0f) : typedArray0.getFloat(6, 0.0f))});
        }
        valueAnimator1.Mmmmmmmmmm(v);
        valueAnimator1.setStartDelay(v1);
        if(typedArray0.hasValue(3)) {
            valueAnimator1.setRepeatCount(typedArray0.getInt(3, 0));
        }
        if(typedArray0.hasValue(4)) {
            valueAnimator1.setRepeatMode(typedArray0.getInt(4, 1));
        }
        int v11 = typedArray0.getResourceId(0, 0);
        if(v11 > 0) {
            valueAnimator1.setInterpolator(AnimationUtils.loadInterpolator(context0, v11));
        }
        typedArray0.recycle();
        return valueAnimator1;
    }
}

