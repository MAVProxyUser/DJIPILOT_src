package me.zhanghai.android.materialprogressbar.internal;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Path;
import android.util.Property;

class ObjectAnimatorCompatBase {
    private static final int NUM_POINTS;

    private static void calculateXYValues(Path path0, float[] arr_f, float[] arr_f1) {
    }

    private static void calculateXYValues(Path path0, int[] arr_v, int[] arr_v1) {
    }

    public static ObjectAnimator ofArgb(Object object0, Property property0, int[] arr_v) {
    }

    public static ObjectAnimator ofArgb(Object object0, String s, int[] arr_v) {
    }

    public static ObjectAnimator ofFloat(Object object0, Property property0, Property property1, Path path0) {
        float[] arr_f = new float[201];
        float[] arr_f1 = new float[201];
        ObjectAnimatorCompatBase.calculateXYValues(path0, arr_f, arr_f1);
        return ObjectAnimator.ofPropertyValuesHolder(object0, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(property0, arr_f), PropertyValuesHolder.ofFloat(property1, arr_f1)});
    }

    public static ObjectAnimator ofFloat(Object object0, String s, String s1, Path path0) {
    }

    public static ObjectAnimator ofInt(Object object0, Property property0, Property property1, Path path0) {
    }

    public static ObjectAnimator ofInt(Object object0, String s, String s1, Path path0) {
        int[] arr_v = new int[201];
        int[] arr_v1 = new int[201];
        ObjectAnimatorCompatBase.calculateXYValues(path0, arr_v, arr_v1);
        return ObjectAnimator.ofPropertyValuesHolder(object0, new PropertyValuesHolder[]{PropertyValuesHolder.ofInt(s, arr_v), PropertyValuesHolder.ofInt(s1, arr_v1)});
    }
}

